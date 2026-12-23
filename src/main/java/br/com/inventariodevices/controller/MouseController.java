package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.MouseDTO;
import br.com.inventariodevices.service.MouseService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mouses")
public class MouseController extends CadastroController<MouseDTO> {

    public MouseController(MouseService service) {
        super(service);
    }
}
