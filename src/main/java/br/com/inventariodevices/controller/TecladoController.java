package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.TecladoDTO;
import br.com.inventariodevices.service.TecladoService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teclados")
public class TecladoController extends CadastroController<TecladoDTO> {

    public TecladoController(TecladoService service) {
        super(service);
    }
}
