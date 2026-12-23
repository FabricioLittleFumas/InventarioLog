package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.MemoriaRamDTO;
import br.com.inventariodevices.service.MemoriaRamService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/memorias-ram")
public class MemoriaRamController extends CadastroController<MemoriaRamDTO> {

    public MemoriaRamController(MemoriaRamService service) {
        super(service);
    }
}
