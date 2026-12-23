package br.com.inventariodevices.service;

import java.util.List;
import br.com.inventariodevices.dto.VinculoDTO;
import br.com.inventariodevices.dto.ComputadorDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.ComputadorRepository;
import org.springframework.stereotype.Service;

@Service
public class ComputadorService extends CadastroService<Computador, ComputadorDTO> {

    private final ComputadorRepository vinculos;

    public ComputadorService(ComputadorRepository repository) {
        super(repository, null);
        this.vinculos = repository;
    }

    @Override
    protected Computador novo() {
        return new Computador();
    }

    @Override
    protected void preencher(Computador item, ComputadorDTO dados) {
        item.setNome(dados.nome());
        item.setFabricante(dados.fabricante());
        item.setModelo(dados.modelo());
        item.setNumeroSerie(dados.numeroSerie());
        item.setUuidBios(dados.uuidBios());
        item.setPatrimonio(dados.patrimonio());
        item.setTipoEquipamento(dados.tipoEquipamento());
        if (dados.status() != null) item.setStatus(dados.status());
        if (dados.dataCadastro() != null) item.setDataCadastro(dados.dataCadastro());
        item.setUltimaColeta(dados.ultimaColeta());
        item.setObservacao(dados.observacao());
    }

    @Override
    protected ComputadorDTO resposta(Computador item) {
        return new ComputadorDTO(item.getId(),
                item.getNome(),
                item.getFabricante(),
                item.getModelo(),
                item.getNumeroSerie(),
                item.getUuidBios(),
                item.getPatrimonio(),
                item.getTipoEquipamento(),
                item.getStatus(),
                item.getDataCadastro(),
                item.getUltimaColeta(),
                item.getObservacao());
    }

    public List<VinculoDTO> listarUsuarios(Long id) {
        obter(id);
        return vinculos.listarUsuarios(id);
    }
}
