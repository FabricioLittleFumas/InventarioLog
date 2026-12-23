package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.InventarioSoftwareDTO;
import br.com.inventariodevices.service.InventarioSoftwareService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventario-softwares")
public class InventarioSoftwareController extends CadastroController<InventarioSoftwareDTO> {

    public InventarioSoftwareController(InventarioSoftwareService service) {
        super(service);
    }
}
