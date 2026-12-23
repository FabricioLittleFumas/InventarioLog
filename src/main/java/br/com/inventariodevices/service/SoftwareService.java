package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.SoftwareDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.SoftwareRepository;
import org.springframework.stereotype.Service;

@Service
public class SoftwareService extends CadastroService<Software, SoftwareDTO> {

    public SoftwareService(SoftwareRepository repository) {
        super(repository, null);
    }

    @Override
    protected Software novo() {
        return new Software();
    }

    @Override
    protected void preencher(Software item, SoftwareDTO dados) {
        item.setNome(dados.nome());
        item.setFabricante(dados.fabricante());
        item.setCategoria(dados.categoria());
        item.setRequerLicenca(dados.requerLicenca());
        item.setAutorizado(dados.autorizado());
        item.setObservacao(dados.observacao());
    }

    @Override
    protected SoftwareDTO resposta(Software item) {
        return new SoftwareDTO(item.getId(),
                item.getNome(),
                item.getFabricante(),
                item.getCategoria(),
                item.getRequerLicenca(),
                item.getAutorizado(),
                item.getObservacao());
    }
}
