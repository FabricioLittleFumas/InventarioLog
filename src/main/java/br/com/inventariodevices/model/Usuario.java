package br.com.inventariodevices.model;

import java.util.LinkedHashSet;
import java.util.Set;
import org.hibernate.annotations.Immutable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuario")
@Getter
@Setter
public class Usuario {

    private static final String NAME_SEQ = "seq_Usuario";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @Column(name = "login")
    private String login;

    @Column(name = "dominio")
    private String dominio;

    @Column(name = "nome_completo")
    private String nomeCompleto;

    @Column(name = "email")
    private String email;

    @Column(name = "ativo")
    private Boolean ativo = true;

    // A associação é mantida pelas coletas, sem exclusão em cascata das entidades.
    @ManyToMany
    @JoinTable(name = "usuario_computador",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "computador_id"))
    @Immutable
    @Setter(lombok.AccessLevel.NONE)
    private Set<Computador> computadores = new LinkedHashSet<>();
}
