package br.com.inventariodevices.model;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "monitor")
@Getter
@Setter
public class Monitor {

    private static final String NAME_SEQ = "seq_Monitor";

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

    @Column(name = "numero_serie")
    private String numeroSerie;

    @Column(name = "resolucao")
    private String resolucao;

    @Column(name = "polegadas", precision = 12, scale = 2)
    private BigDecimal polegadas;

    @Column(name = "patrimonio")
    private String patrimonio;
}
