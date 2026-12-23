package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.MemoriaRamDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.MemoriaRamRepository;
import org.springframework.stereotype.Service;

@Service
public class MemoriaRamService extends CadastroService<MemoriaRam, MemoriaRamDTO> {

    public MemoriaRamService(MemoriaRamRepository repository) {
        super(repository, "inventario");
    }

    @Override
    protected MemoriaRam novo() {
        return new MemoriaRam();
    }

    @Override
    protected void preencher(MemoriaRam item, MemoriaRamDTO dados) {
        item.setInventario(referencia(Inventario.class, dados.inventarioId()));
        item.setFabricante(dados.fabricante());
        item.setModelo(dados.modelo());
        item.setNumeroSerie(dados.numeroSerie());
        item.setCapacidadeGb(dados.capacidadeGb());
        item.setTipo(dados.tipo());
        item.setVelocidadeMhz(dados.velocidadeMhz());
        item.setSlot(dados.slot());
    }

    @Override
    protected MemoriaRamDTO resposta(MemoriaRam item) {
        return new MemoriaRamDTO(item.getId(),
                item.getInventario() == null ? null : item.getInventario().getId(),
                item.getFabricante(),
                item.getModelo(),
                item.getNumeroSerie(),
                item.getCapacidadeGb(),
                item.getTipo(),
                item.getVelocidadeMhz(),
                item.getSlot());
    }
}
