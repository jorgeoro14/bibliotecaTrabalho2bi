package com.jorge.biblioteca.service;

import com.jorge.biblioteca.dto.AutorRequest;
import com.jorge.biblioteca.dto.AutorResponse;
import com.jorge.biblioteca.model.Autor;
import com.jorge.biblioteca.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepository repository;

    public AutorService(AutorRepository repository){
        this.repository = repository;
    }
    public AutorResponse criar(AutorRequest request){
        if(request.nome()== null || request.nome().isBlank()){
            throw new IllegalArgumentException("O nome é obrigatório");
        }
        if (request.nacionalidade() == null || request.nacionalidade().isBlank()){
            throw new IllegalArgumentException("A nacionalidade é obrigatória");
        }
        Autor autor = new Autor();
        autor.setNome(request.nome());
        autor.setNacionalidade(request.nacionalidade());

        Autor salvo = repository.save(autor);
        return toResponse(salvo);
    }
    public List<AutorResponse> listar(){
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    private AutorResponse toResponse(Autor autor) {
        return new AutorResponse(autor.getId(), autor.getNome(), autor.getNacionalidade());
    }
}
