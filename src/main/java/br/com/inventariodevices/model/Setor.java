package br.com.inventariodevices.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "setor")
@Getter
@Setter
public class Setor {

    private static final String NAME_SEQ = "seq_Setor";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = NAME_SEQ)
    @SequenceGenerator(name = NAME_SEQ, sequenceName = NAME_SEQ, initialValue = 100, allocationSize = 1)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "caminho_completo", columnDefinition = "text")
    private String caminhoCompleto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "setor_pai_id")
    private Setor setorPai;
}
