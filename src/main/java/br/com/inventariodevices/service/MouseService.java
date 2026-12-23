package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.MouseDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.MouseRepository;
import org.springframework.stereotype.Service;

@Service
public class MouseService extends CadastroService<Mouse, MouseDTO> {

    public MouseService(MouseRepository repository) {
        super(repository, "inventario");
    }

    @Override
    protected Mouse novo() {
        return new Mouse();
    }

    @Override
    protected void preencher(Mouse item, MouseDTO dados) {
        item.setInventario(referencia(Inventario.class, dados.inventarioId()));
        item.setNome(dados.nome());
        item.setFabricante(dados.fabricante());
        item.setModelo(dados.modelo());
        item.setNumeroSerie(dados.numeroSerie());
        item.setTipoConexao(dados.tipoConexao());
    }

    @Override
    protected MouseDTO resposta(Mouse item) {
        return new MouseDTO(item.getId(),
                item.getInventario() == null ? null : item.getInventario().getId(),
                item.getNome(),
                item.getFabricante(),
                item.getModelo(),
                item.getNumeroSerie(),
                item.getTipoConexao());
    }
}
