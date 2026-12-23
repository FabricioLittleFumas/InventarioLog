package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.ProcessadorDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.ProcessadorRepository;
import org.springframework.stereotype.Service;

@Service
public class ProcessadorService extends CadastroService<Processador, ProcessadorDTO> {

    public ProcessadorService(ProcessadorRepository repository) {
        super(repository, "inventario");
    }

    @Override
    protected Processador novo() {
        return new Processador();
    }

    @Override
    protected void preencher(Processador item, ProcessadorDTO dados) {
        item.setInventario(referencia(Inventario.class, dados.inventarioId()));
        item.setNome(dados.nome());
        item.setFabricante(dados.fabricante());
        item.setModelo(dados.modelo());
        item.setFrequenciaMhz(dados.frequenciaMhz());
        item.setQuantidadeNucleos(dados.quantidadeNucleos());
        item.setProcessadoresLogicos(dados.processadoresLogicos());
        item.setProcessorId(dados.processorId());
    }

    @Override
    protected ProcessadorDTO resposta(Processador item) {
        return new ProcessadorDTO(item.getId(),
                item.getInventario() == null ? null : item.getInventario().getId(),
                item.getNome(),
                item.getFabricante(),
                item.getModelo(),
                item.getFrequenciaMhz(),
                item.getQuantidadeNucleos(),
                item.getProcessadoresLogicos(),
                item.getProcessorId());
    }
}
