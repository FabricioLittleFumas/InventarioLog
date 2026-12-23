package br.com.inventariodevices.model;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "inventario_software")
@Getter
@Setter
public class InventarioSoftware {

    private static final String NAME_SEQ = "seq_InventarioSoftware";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventario_id")
    private Inventario inventario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "software_id")
    private Software software;

    @Column(name = "versao")
    private String versao;

    @Column(name = "arquitetura")
    private String arquitetura;

    @Column(name = "data_instalacao")
    private LocalDateTime dataInstalacao;

    @Column(name = "nome_original", columnDefinition = "text")
    private String nomeOriginal;

    @Column(name = "diretorio_instalacao", columnDefinition = "text")
    private String diretorioInstalacao;
}
