package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.SistemaOperacionalDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.SistemaOperacionalRepository;
import org.springframework.stereotype.Service;

@Service
public class SistemaOperacionalService extends CadastroService<SistemaOperacional, SistemaOperacionalDTO> {

    public SistemaOperacionalService(SistemaOperacionalRepository repository) {
        super(repository, null);
    }

    @Override
    protected SistemaOperacional novo() {
        return new SistemaOperacional();
    }

    @Override
    protected void preencher(SistemaOperacional item, SistemaOperacionalDTO dados) {
        item.setNome(dados.nome());
        item.setVersao(dados.versao());
        item.setArquitetura(dados.arquitetura());
        item.setBuild(dados.build());
        item.setFabricante(dados.fabricante());
    }

    @Override
    protected SistemaOperacionalDTO resposta(SistemaOperacional item) {
        return new SistemaOperacionalDTO(item.getId(),
                item.getNome(),
                item.getVersao(),
                item.getArquitetura(),
                item.getBuild(),
                item.getFabricante());
    }
}
