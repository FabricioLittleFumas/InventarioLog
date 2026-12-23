package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.MonitorDTO;
import br.com.inventariodevices.service.MonitorService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/monitores")
public class MonitorController extends CadastroController<MonitorDTO> {

    public MonitorController(MonitorService service) {
        super(service);
    }
}
