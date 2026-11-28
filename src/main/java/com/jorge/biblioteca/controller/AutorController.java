package com.jorge.biblioteca.controller;

import com.jorge.biblioteca.dto.AutorRequest;
import com.jorge.biblioteca.dto.AutorResponse;
import com.jorge.biblioteca.dto.LivroResponse;
import com.jorge.biblioteca.service.AutorService;
import com.jorge.biblioteca.service.LivroService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {
    private final AutorService service;
    private final LivroService livroService;

    public AutorController(AutorService service, LivroService livroService) {
        this.service = service;
        this.livroService = livroService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AutorResponse criar(@RequestBody AutorRequest request){
        return service.criar(request);
    }

    @GetMapping
    public List<AutorResponse> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public AutorResponse buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public AutorResponse atualizar(@PathVariable Long id, @RequestBody AutorRequest request){
        return service.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id){
        service.excluir(id);
    }

    @GetMapping("/{id}/livros")
    public List<LivroResponse> listarLivros(@PathVariable Long id){
        return livroService.listarPorAutor(id);
    }
}
