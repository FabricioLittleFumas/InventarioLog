package br.com.inventariodevices.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "inventario")
@Getter
@Setter
public class Inventario {

    private static final String NAME_SEQ = "seq_Inventario";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "computador_id")
    private Computador computador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "setor_id")
    private Setor setor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sistema_operacional_id")
    private SistemaOperacional sistemaOperacional;

    @Column(name = "data_coleta")
    private LocalDateTime dataColeta;

    @Column(name = "data_importacao")
    private LocalDateTime dataImportacao = LocalDateTime.now();

    @Column(name = "nome_computador")
    private String nomeComputador;

    @Column(name = "memoria_total_gb", precision = 12, scale = 2)
    private BigDecimal memoriaTotalGb;

    @Column(name = "endereco_ip")
    private String enderecoIp;

    @Column(name = "endereco_mac")
    private String enderecoMac;

    @Column(name = "total_programas_informado")
    private Integer totalProgramasInformado;

    @Column(name = "registro_original", columnDefinition = "text")
    private String registroOriginal;
}
