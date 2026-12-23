package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.InventarioDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.InventarioRepository;
import org.springframework.stereotype.Service;

@Service
public class InventarioService extends CadastroService<Inventario, InventarioDTO> {

    public InventarioService(InventarioRepository repository) {
        super(repository, "computador");
    }

    @Override
    protected Inventario novo() {
        return new Inventario();
    }

    @Override
    protected void preencher(Inventario item, InventarioDTO dados) {
        item.setComputador(referencia(Computador.class, dados.computadorId()));
        item.setUsuario(referencia(Usuario.class, dados.usuarioId()));
        item.setSetor(referencia(Setor.class, dados.setorId()));
        item.setSistemaOperacional(referencia(SistemaOperacional.class, dados.sistemaOperacionalId()));
        item.setDataColeta(dados.dataColeta());
        if (dados.dataImportacao() != null) item.setDataImportacao(dados.dataImportacao());
        item.setNomeComputador(dados.nomeComputador());
        item.setMemoriaTotalGb(dados.memoriaTotalGb());
        item.setEnderecoIp(dados.enderecoIp());
        item.setEnderecoMac(dados.enderecoMac());
        item.setTotalProgramasInformado(dados.totalProgramasInformado());
        item.setRegistroOriginal(dados.registroOriginal());
    }

    @Override
    protected InventarioDTO resposta(Inventario item) {
        return new InventarioDTO(item.getId(),
                item.getComputador() == null ? null : item.getComputador().getId(),
                item.getUsuario() == null ? null : item.getUsuario().getId(),
                item.getSetor() == null ? null : item.getSetor().getId(),
                item.getSistemaOperacional() == null ? null : item.getSistemaOperacional().getId(),
                item.getDataColeta(),
                item.getDataImportacao(),
                item.getNomeComputador(),
                item.getMemoriaTotalGb(),
                item.getEnderecoIp(),
                item.getEnderecoMac(),
                item.getTotalProgramasInformado(),
                item.getRegistroOriginal());
    }
}
