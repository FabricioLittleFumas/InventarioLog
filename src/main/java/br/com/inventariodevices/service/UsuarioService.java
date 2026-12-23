package br.com.inventariodevices.service;

import java.util.List;
import br.com.inventariodevices.dto.VinculoDTO;
import br.com.inventariodevices.dto.UsuarioDTO;
import br.com.inventariodevices.model.*;
import br.com.inventariodevices.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService extends CadastroService<Usuario, UsuarioDTO> {

    private final UsuarioRepository vinculos;

    public UsuarioService(UsuarioRepository repository) {
        super(repository, null);
        this.vinculos = repository;
    }

    @Override
    protected Usuario novo() {
        return new Usuario();
    }

    @Override
    protected void preencher(Usuario item, UsuarioDTO dados) {
        item.setLogin(dados.login());
        item.setDominio(dados.dominio());
        item.setNomeCompleto(dados.nomeCompleto());
        item.setEmail(dados.email());
        if (dados.ativo() != null) item.setAtivo(dados.ativo());
    }

    @Override
    protected UsuarioDTO resposta(Usuario item) {
        return new UsuarioDTO(item.getId(),
                item.getLogin(),
                item.getDominio(),
                item.getNomeCompleto(),
                item.getEmail(),
                item.getAtivo());
    }

    public List<VinculoDTO> listarComputadores(Long id) {
        obter(id);
        return vinculos.listarComputadores(id);
    }
}
