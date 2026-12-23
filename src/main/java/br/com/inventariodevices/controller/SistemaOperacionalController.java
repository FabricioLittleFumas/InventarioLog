package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.SistemaOperacionalDTO;
import br.com.inventariodevices.service.SistemaOperacionalService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sistemas-operacionais")
public class SistemaOperacionalController extends CadastroController<SistemaOperacionalDTO> {

    public SistemaOperacionalController(SistemaOperacionalService service) {
        super(service);
    }
}
