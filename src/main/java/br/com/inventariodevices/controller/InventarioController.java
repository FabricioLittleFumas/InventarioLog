package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.InventarioDTO;
import br.com.inventariodevices.service.InventarioService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventarios")
public class InventarioController extends CadastroController<InventarioDTO> {

    public InventarioController(InventarioService service) {
        super(service);
    }
}
