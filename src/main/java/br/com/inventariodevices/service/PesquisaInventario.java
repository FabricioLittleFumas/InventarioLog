package br.com.inventariodevices.service;

import br.com.inventariodevices.model.Inventario;
import br.com.inventariodevices.model.InventarioSoftware;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.metamodel.Attribute;
import java.util.ArrayList;
import java.time.LocalDateTime;
import org.springframework.data.jpa.domain.Specification;

final class PesquisaInventario {
    private PesquisaInventario() {}

    private static Expression<String> normalizar(CriteriaBuilder cb, Expression<String> valor) {
        return cb.function("translate", String.class, cb.lower(valor),
                cb.literal("áàâãäéèêëíìîïóòôöõúùûüç"), cb.literal("aaaaaeeeeiiiiooooouuuuc"));
    }

    static <E> Specification<E> contem(String busca) {
        return (root, query, cb) -> {
            var campos = new ArrayList<Expression<String>>();
            for (var atributo : root.getModel().getSingularAttributes()) {
                String nome = atributo.getName();
                if (nome.equals("registroOriginal")) continue;
                var campo = root.get(nome);
                if (atributo.getPersistentAttributeType() == Attribute.PersistentAttributeType.MANY_TO_ONE) {
                    campos.add(root.join(nome, JoinType.LEFT).get("id").cast(String.class));
                } else if (atributo.getJavaType() == Boolean.class) {
                    campos.add(cb.<String>selectCase().when(cb.isTrue(root.get(nome)), "Sim")
                            .when(cb.isFalse(root.get(nome)), "Não").otherwise(""));
                } else {
                    campos.add(campo.cast(String.class));
                    if (atributo.getJavaType() == LocalDateTime.class) {
                        campos.add(cb.function("to_char", String.class, campo, cb.literal("DD/MM/YYYY HH24:MI:SS")));
                    }
                }
            }
            if (root.getJavaType().equals(Inventario.class)) {
                campos.add(root.join("usuario", JoinType.LEFT).get("login"));
                campos.add(root.join("setor", JoinType.LEFT).get("nome"));
                campos.add(root.get("computador").get("nome"));
            }
            if (root.getJavaType().equals(InventarioSoftware.class)) {
                Expression<String> nome = root.get("software").get("nome");
                campos.add(nome);
                var numero = cb.function("regexp_substr", String.class,
                        root.get("inventario").get("registroOriginal"),
                        cb.literal("\"AnyDesk_ID\"[ ]*:[ ]*\"([0-9]+)\""), cb.literal(1), cb.literal(1), cb.literal(""), cb.literal(1));
                campos.add(cb.<String>selectCase().when(cb.equal(cb.lower(nome), "anydesk"),
                        cb.concat("AnyDesk - ", numero)).otherwise(""));
            }
            var termo = normalizar(cb, cb.literal(busca));
            return cb.or(campos.stream().map(c -> cb.gt(cb.locate(normalizar(cb, c), termo), 0))
                    .toArray(Predicate[]::new));
        };
    }
}
