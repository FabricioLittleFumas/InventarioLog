-- O Hibernate converte nomes compostos para snake_case no PostgreSQL.
ALTER SEQUENCE sq_user RENAME TO seq_user;
LOCK TABLE users IN ACCESS EXCLUSIVE MODE;
SELECT setval('seq_user', GREATEST(100, (SELECT max(user_id)::bigint + 1 FROM users),
    (SELECT last_value + CASE WHEN is_called THEN 1 ELSE 0 END FROM seq_user)), false);

DO $$
DECLARE
    entidade record;
    proximo bigint;
    anterior bigint;
BEGIN
    FOR entidade IN
        SELECT * FROM (VALUES
            ('computador', 'seq_computador'),
            ('disco', 'seq_disco'),
            ('inventario', 'seq_inventario'),
            ('inventario_software', 'seq_inventario_software'),
            ('log_system', 'seq_log_system'),
            ('memoria_ram', 'seq_memoria_ram'),
            ('monitor', 'seq_monitor'),
            ('mouse', 'seq_mouse'),
            ('processador', 'seq_processador'),
            ('refresh_tokens', 'seq_refresh_token'),
            ('setor', 'seq_setor'),
            ('sistema_operacional', 'seq_sistema_operacional'),
            ('software', 'seq_software'),
            ('teclado', 'seq_teclado'),
            ('usuario', 'seq_usuario')
        ) AS m(tabela, sequencia)
    LOOP
        EXECUTE format('LOCK TABLE %I IN ACCESS EXCLUSIVE MODE', entidade.tabela);
        anterior := pg_sequence_last_value(pg_get_serial_sequence(entidade.tabela, 'id')::regclass);
        EXECUTE format('SELECT greatest(100, max(id) + 1, $1 + 1) FROM %I', entidade.tabela)
            INTO proximo USING anterior;
        EXECUTE format('ALTER TABLE %I ALTER COLUMN id DROP IDENTITY IF EXISTS', entidade.tabela);
        EXECUTE format('CREATE SEQUENCE %I START WITH 100 INCREMENT BY 1 OWNED BY %I.id',
                       entidade.sequencia, entidade.tabela);
        PERFORM setval(entidade.sequencia::regclass, proximo, false);
        EXECUTE format('ALTER TABLE %I ALTER COLUMN id SET DEFAULT nextval(%L::regclass)',
                       entidade.tabela, entidade.sequencia);
    END LOOP;
END $$;
