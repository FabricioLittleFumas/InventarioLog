package br.com.inventariodevices.model;

import br.com.inventariodevices.enums.TipoEquipamento;
import br.com.inventariodevices.enums.StatusEquipamento;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;
import org.hibernate.annotations.Immutable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "computador")
@Getter
@Setter
public class Computador {

    private static final String NAME_SEQ = "seq_Computador";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "fabricante")
    private String fabricante;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "numero_serie")
    private String numeroSerie;

    @Column(name = "uuid_bios")
    private String uuidBios;

    @Column(name = "patrimonio")
    private String patrimonio;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_equipamento")
    private TipoEquipamento tipoEquipamento;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusEquipamento status = StatusEquipamento.ATIVO;

    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro = LocalDateTime.now();

    @Column(name = "ultima_coleta")
    private LocalDateTime ultimaColeta;

    @Column(name = "observacao", columnDefinition = "text")
    private String observacao;

    // A associação é mantida pelas coletas, sem exclusão em cascata das entidades.
    @ManyToMany(mappedBy = "computadores")
    @Immutable
    @Setter(lombok.AccessLevel.NONE)
    private Set<Usuario> usuarios = new LinkedHashSet<>();
}
