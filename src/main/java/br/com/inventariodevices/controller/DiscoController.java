package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.DiscoDTO;
import br.com.inventariodevices.service.DiscoService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/discos")
public class DiscoController extends CadastroController<DiscoDTO> {

    public DiscoController(DiscoService service) {
        super(service);
    }
}
