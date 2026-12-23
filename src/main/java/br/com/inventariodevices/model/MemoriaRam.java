package br.com.inventariodevices.model;

import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "memoria_ram")
@Getter
@Setter
public class MemoriaRam {

    private static final String NAME_SEQ = "seq_MemoriaRam";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventario_id")
    private Inventario inventario;

    @Column(name = "fabricante")
    private String fabricante;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "numero_serie")
    private String numeroSerie;

    @Column(name = "capacidade_gb", precision = 12, scale = 2)
    private BigDecimal capacidadeGb;

    @Column(name = "tipo")
    private String tipo;

    @Column(name = "velocidade_mhz")
    private Integer velocidadeMhz;

    @Column(name = "slot")
    private String slot;
}
