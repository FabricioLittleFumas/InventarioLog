package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.InventarioSoftwareDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.InventarioSoftwareRepository;
import org.springframework.stereotype.Service;

@Service
public class InventarioSoftwareService extends CadastroService<InventarioSoftware, InventarioSoftwareDTO> {

    public InventarioSoftwareService(InventarioSoftwareRepository repository) {
        super(repository, "inventario", true);
    }

    @Override
    protected InventarioSoftware novo() {
        return new InventarioSoftware();
    }

    @Override
    protected void preencher(InventarioSoftware item, InventarioSoftwareDTO dados) {
        item.setInventario(referencia(Inventario.class, dados.inventarioId()));
        item.setSoftware(referencia(Software.class, dados.softwareId()));
        item.setVersao(dados.versao());
        item.setArquitetura(dados.arquitetura());
        item.setDataInstalacao(dados.dataInstalacao());
        item.setNomeOriginal(dados.nomeOriginal());
        item.setDiretorioInstalacao(dados.diretorioInstalacao());
    }

    @Override
    protected InventarioSoftwareDTO resposta(InventarioSoftware item) {
        return new InventarioSoftwareDTO(item.getId(),
                item.getInventario() == null ? null : item.getInventario().getId(),
                item.getSoftware() == null ? null : item.getSoftware().getId(),
                item.getVersao(),
                item.getArquitetura(),
                item.getDataInstalacao(),
                item.getNomeOriginal(),
                item.getDiretorioInstalacao());
    }
}
