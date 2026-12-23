package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.TecladoDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.TecladoRepository;
import org.springframework.stereotype.Service;

@Service
public class TecladoService extends CadastroService<Teclado, TecladoDTO> {

    public TecladoService(TecladoRepository repository) {
        super(repository, "inventario");
    }

    @Override
    protected Teclado novo() {
        return new Teclado();
    }

    @Override
    protected void preencher(Teclado item, TecladoDTO dados) {
        item.setInventario(referencia(Inventario.class, dados.inventarioId()));
        item.setNome(dados.nome());
        item.setFabricante(dados.fabricante());
        item.setModelo(dados.modelo());
        item.setNumeroSerie(dados.numeroSerie());
        item.setLayout(dados.layout());
        item.setTipoConexao(dados.tipoConexao());
    }

    @Override
    protected TecladoDTO resposta(Teclado item) {
        return new TecladoDTO(item.getId(),
                item.getInventario() == null ? null : item.getInventario().getId(),
                item.getNome(),
                item.getFabricante(),
                item.getModelo(),
                item.getNumeroSerie(),
                item.getLayout(),
                item.getTipoConexao());
    }
}
