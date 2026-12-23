package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.ComputadorDTO;
import br.com.inventariodevices.service.ComputadorService;
import java.util.List;
import br.com.inventariodevices.dto.VinculoDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/computadores")
public class ComputadorController extends CadastroController<ComputadorDTO> {

    private final ComputadorService vinculos;

    public ComputadorController(ComputadorService service) {
        super(service);
        this.vinculos = service;
    }

    @GetMapping("/{id}/usuarios")
    public List<VinculoDTO> listarUsuarios(@PathVariable Long id) {
        return vinculos.listarUsuarios(id);
    }
}
