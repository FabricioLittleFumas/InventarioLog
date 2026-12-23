package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.DiscoDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.DiscoRepository;
import org.springframework.stereotype.Service;

@Service
public class DiscoService extends CadastroService<Disco, DiscoDTO> {

    public DiscoService(DiscoRepository repository) {
        super(repository, "inventario");
    }

    @Override
    protected Disco novo() {
        return new Disco();
    }

    @Override
    protected void preencher(Disco item, DiscoDTO dados) {
        item.setInventario(referencia(Inventario.class, dados.inventarioId()));
        item.setModelo(dados.modelo());
        item.setFabricante(dados.fabricante());
        item.setNumeroSerie(dados.numeroSerie());
        item.setTipoDisco(dados.tipoDisco());
        item.setCapacidadeGb(dados.capacidadeGb());
        item.setEspacoLivreGb(dados.espacoLivreGb());
        item.setInterfaceConexao(dados.interfaceConexao());
        item.setStatus(dados.status());
    }

    @Override
    protected DiscoDTO resposta(Disco item) {
        return new DiscoDTO(item.getId(),
                item.getInventario() == null ? null : item.getInventario().getId(),
                item.getModelo(),
                item.getFabricante(),
                item.getNumeroSerie(),
                item.getTipoDisco(),
                item.getCapacidadeGb(),
                item.getEspacoLivreGb(),
                item.getInterfaceConexao(),
                item.getStatus());
    }
}
