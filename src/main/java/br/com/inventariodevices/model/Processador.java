package br.com.inventariodevices.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "processador")
@Getter
@Setter
public class Processador {

    private static final String NAME_SEQ = "seq_Processador";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventario_id")
    private Inventario inventario;

    @Column(name = "nome")
    private String nome;

    @Column(name = "fabricante")
    private String fabricante;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "frequencia_mhz")
    private Integer frequenciaMhz;

    @Column(name = "quantidade_nucleos")
    private Integer quantidadeNucleos;

    @Column(name = "processadores_logicos")
    private Integer processadoresLogicos;

    @Column(name = "processor_id")
    private String processorId;
}
