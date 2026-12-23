package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.UsuarioDTO;
import br.com.inventariodevices.service.UsuarioService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios-inventario")
public class UsuarioController extends CadastroController<UsuarioDTO> {

    public UsuarioController(UsuarioService service) {
        super(service);
    }
}
