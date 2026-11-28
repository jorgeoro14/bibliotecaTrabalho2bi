package com.jorge.biblioteca.service;

import com.jorge.biblioteca.dto.AutorRequest;
import com.jorge.biblioteca.dto.AutorResponse;
import com.jorge.biblioteca.exception.RecursoNaoEncontradoException;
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

    public AutorResponse buscarPorId(Long id){
        return toResponse(buscarAutorOuFalhar(id));
    }

    public AutorResponse atualizar(Long id, AutorRequest request){
        if(request.nome()== null || request.nome().isBlank()){
            throw new IllegalArgumentException("O nome é obrigatório");
        }
        if (request.nacionalidade() == null || request.nacionalidade().isBlank()){
            throw new IllegalArgumentException("A nacionalidade é obrigatória");
        }
        Autor autor = buscarAutorOuFalhar(id);
        autor.setNome(request.nome());
        autor.setNacionalidade(request.nacionalidade());

        Autor atualizado = repository.save(autor);
        return toResponse(atualizado);
    }

    public void excluir(Long id){
        Autor autor = buscarAutorOuFalhar(id);
        repository.delete(autor);
    }

    private Autor buscarAutorOuFalhar(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado com id " + id));
    }

    private AutorResponse toResponse(Autor autor) {
        return new AutorResponse(autor.getId(), autor.getNome(), autor.getNacionalidade());
    }
}
