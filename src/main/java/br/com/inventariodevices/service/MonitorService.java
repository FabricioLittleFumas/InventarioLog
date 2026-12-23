package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.MonitorDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.MonitorRepository;
import org.springframework.stereotype.Service;

@Service
public class MonitorService extends CadastroService<Monitor, MonitorDTO> {

    public MonitorService(MonitorRepository repository) {
        super(repository, "inventario");
    }

    @Override
    protected Monitor novo() {
        return new Monitor();
    }

    @Override
    protected void preencher(Monitor item, MonitorDTO dados) {
        item.setInventario(referencia(Inventario.class, dados.inventarioId()));
        item.setNome(dados.nome());
        item.setFabricante(dados.fabricante());
        item.setModelo(dados.modelo());
        item.setNumeroSerie(dados.numeroSerie());
        item.setResolucao(dados.resolucao());
        item.setPolegadas(dados.polegadas());
        item.setPatrimonio(dados.patrimonio());
    }

    @Override
    protected MonitorDTO resposta(Monitor item) {
        return new MonitorDTO(item.getId(),
                item.getInventario() == null ? null : item.getInventario().getId(),
                item.getNome(),
                item.getFabricante(),
                item.getModelo(),
                item.getNumeroSerie(),
                item.getResolucao(),
                item.getPolegadas(),
                item.getPatrimonio());
    }
}
