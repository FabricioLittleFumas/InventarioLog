package br.com.inventariodevices.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "sistema_operacional")
@Getter
@Setter
public class SistemaOperacional {

    private static final String NAME_SEQ = "seq_SistemaOperacional";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "versao")
    private String versao;

    @Column(name = "arquitetura")
    private String arquitetura;

    @Column(name = "build")
    private String build;

    @Column(name = "fabricante")
    private String fabricante;
}
