package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.UsuarioDTO;
import br.com.inventariodevices.service.UsuarioService;
import java.util.List;
import br.com.inventariodevices.dto.VinculoDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios-inventario")
public class UsuarioController extends CadastroController<UsuarioDTO> {

    private final UsuarioService vinculos;

    public UsuarioController(UsuarioService service) {
        super(service);
        this.vinculos = service;
    }

    @GetMapping("/{id}/computadores")
    public List<VinculoDTO> listarComputadores(@PathVariable Long id) {
        return vinculos.listarComputadores(id);
    }
}
