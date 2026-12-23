package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.ComputadorDTO;
import br.com.inventariodevices.service.ComputadorService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/computadores")
public class ComputadorController extends CadastroController<ComputadorDTO> {

    public ComputadorController(ComputadorService service) {
        super(service);
    }
}
