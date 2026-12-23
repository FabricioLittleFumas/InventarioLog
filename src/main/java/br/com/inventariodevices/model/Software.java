package br.com.inventariodevices.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "software")
@Getter
@Setter
public class Software {

    private static final String NAME_SEQ = "seq_Software";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "fabricante")
    private String fabricante;

    @Column(name = "categoria")
    private String categoria;

    @Column(name = "requer_licenca")
    private Boolean requerLicenca;

    @Column(name = "autorizado")
    private Boolean autorizado;

    @Column(name = "observacao", columnDefinition = "text")
    private String observacao;
}
