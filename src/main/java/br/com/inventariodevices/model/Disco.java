package br.com.inventariodevices.model;

import br.com.inventariodevices.enums.TipoDisco;
import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "disco")
@Getter
@Setter
public class Disco {

    private static final String NAME_SEQ = "seq_Disco";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventario_id")
    private Inventario inventario;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "fabricante")
    private String fabricante;

    @Column(name = "numero_serie")
    private String numeroSerie;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_disco")
    private TipoDisco tipoDisco;

    @Column(name = "capacidade_gb", precision = 12, scale = 2)
    private BigDecimal capacidadeGb;

    @Column(name = "espaco_livre_gb", precision = 12, scale = 2)
    private BigDecimal espacoLivreGb;

    @Column(name = "interface_conexao")
    private String interfaceConexao;

    @Column(name = "status")
    private String status;
}
