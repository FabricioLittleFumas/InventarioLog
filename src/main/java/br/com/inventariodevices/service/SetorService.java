package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.SetorDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.SetorRepository;
import org.springframework.stereotype.Service;

@Service
public class SetorService extends CadastroService<Setor, SetorDTO> {

    public SetorService(SetorRepository repository) {
        super(repository, null);
    }

    @Override
    protected Setor novo() {
        return new Setor();
    }

    @Override
    protected void preencher(Setor item, SetorDTO dados) {
        item.setNome(dados.nome());
        item.setCaminhoCompleto(dados.caminhoCompleto());
        item.setSetorPai(referencia(Setor.class, dados.setorPaiId()));
        for (Setor pai = item.getSetorPai(); pai != null; pai = pai.getSetorPai()) {
            if (pai == item) throw invalido("Hierarquia circular de setores");
        }
    }

    @Override
    protected SetorDTO resposta(Setor item) {
        return new SetorDTO(item.getId(),
                item.getNome(),
                item.getCaminhoCompleto(),
                item.getSetorPai() == null ? null : item.getSetorPai().getId());
    }
}
