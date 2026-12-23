package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.SoftwareDTO;
import br.com.inventariodevices.service.SoftwareService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/softwares")
public class SoftwareController extends CadastroController<SoftwareDTO> {

    public SoftwareController(SoftwareService service) {
        super(service);
    }
}
