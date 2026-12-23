package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.SetorDTO;
import br.com.inventariodevices.service.SetorService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/setores")
public class SetorController extends CadastroController<SetorDTO> {

    public SetorController(SetorService service) {
        super(service);
    }
}
