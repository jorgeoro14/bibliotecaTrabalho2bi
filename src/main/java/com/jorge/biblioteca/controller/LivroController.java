package com.jorge.biblioteca.controller;

import com.jorge.biblioteca.dto.LivroRequest;
import com.jorge.biblioteca.dto.LivroResponse;
import com.jorge.biblioteca.service.LivroService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {
    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LivroResponse criar(@RequestBody LivroRequest request) {
        return service.criar(request);
    }

    @GetMapping
    public List<LivroResponse> listar(@RequestParam(required = false) String titulo,
                                       @RequestParam(required = false) Integer anoPublicacao) {
        return service.listar(titulo, anoPublicacao);
    }

    @GetMapping("/{id}")
    public LivroResponse buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public LivroResponse atualizar(@PathVariable Long id, @RequestBody LivroRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
