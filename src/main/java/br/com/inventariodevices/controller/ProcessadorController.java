package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.ProcessadorDTO;
import br.com.inventariodevices.service.ProcessadorService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/processadores")
public class ProcessadorController extends CadastroController<ProcessadorDTO> {

    public ProcessadorController(ProcessadorService service) {
        super(service);
    }
}
