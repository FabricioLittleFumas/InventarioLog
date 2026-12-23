package br.com.inventariodevices.controller;

import br.com.inventariodevices.dto.PaginaResposta;
import br.com.inventariodevices.service.CadastroService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

public abstract class CadastroController<D> {

    private final CadastroService<?, D> service;

    protected CadastroController(CadastroService<?, D> service) {
        this.service = service;
    }

    @GetMapping
    public PaginaResposta<D> listar(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) Long computadorId,
            @RequestParam(required = false) Long inventarioId,
            @RequestParam(defaultValue = "") String busca) {
        return service.listar(page, size, computadorId, inventarioId, busca);
    }

    @GetMapping("/{id}")
    public D obter(@PathVariable Long id) {
        return service.obter(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public D criar(@Valid @RequestBody D dados) {
        return service.criar(dados);
    }

    @PutMapping("/{id}")
    public D atualizar(@PathVariable Long id, @Valid @RequestBody D dados) {
        return service.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail conflito() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Registro duplicado ou vinculado a outros dados.");
    }
}
