package com.jorge.biblioteca.controller;

import com.jorge.biblioteca.dto.UsuarioRequest;
import com.jorge.biblioteca.dto.UsuarioResponse;
import com.jorge.biblioteca.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse cadastrar(@RequestBody UsuarioRequest request) {
        return service.cadastrar(request);
    }
}
