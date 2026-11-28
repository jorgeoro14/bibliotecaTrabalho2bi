package com.jorge.biblioteca.controller;

import com.jorge.biblioteca.dto.AutorRequest;
import com.jorge.biblioteca.dto.AutorResponse;
import com.jorge.biblioteca.service.AutorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {
    private final AutorService service;

    public AutorController(AutorService service) {
        this.service = service;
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
}
