-- Um vínculo por par. A contagem preserva o vínculo até a última coleta.
LOCK TABLE inventario IN SHARE ROW EXCLUSIVE MODE;

CREATE TABLE usuario_computador (
    usuario_id bigint NOT NULL REFERENCES usuario(id) ON DELETE CASCADE,
    computador_id bigint NOT NULL REFERENCES computador(id) ON DELETE CASCADE,
    coletas bigint NOT NULL CHECK (coletas >= 0),
    PRIMARY KEY (usuario_id, computador_id)
);
CREATE INDEX idx_usuario_computador_pc ON usuario_computador(computador_id);

INSERT INTO usuario_computador (usuario_id, computador_id, coletas)
SELECT usuario_id, computador_id, count(*)
FROM inventario WHERE usuario_id IS NOT NULL
GROUP BY usuario_id, computador_id;

CREATE FUNCTION sincronizar_usuario_computador() RETURNS trigger
LANGUAGE plpgsql AS $$
BEGIN
    IF TG_OP = 'UPDATE' AND OLD.usuario_id IS NOT DISTINCT FROM NEW.usuario_id
       AND OLD.computador_id = NEW.computador_id THEN
        RETURN NULL;
    END IF;
    IF TG_OP <> 'INSERT' AND OLD.usuario_id IS NOT NULL THEN
        UPDATE usuario_computador SET coletas = coletas - 1
        WHERE usuario_id = OLD.usuario_id AND computador_id = OLD.computador_id;
        DELETE FROM usuario_computador
        WHERE usuario_id = OLD.usuario_id AND computador_id = OLD.computador_id AND coletas = 0;
    END IF;
    IF TG_OP <> 'DELETE' AND NEW.usuario_id IS NOT NULL THEN
        INSERT INTO usuario_computador VALUES (NEW.usuario_id, NEW.computador_id, 1)
        ON CONFLICT (usuario_id, computador_id)
        DO UPDATE SET coletas = usuario_computador.coletas + 1;
    END IF;
    RETURN NULL;
END $$;

CREATE TRIGGER vinculos_inventario
AFTER INSERT OR DELETE OR UPDATE OF usuario_id, computador_id ON inventario
FOR EACH ROW EXECUTE FUNCTION sincronizar_usuario_computador();
