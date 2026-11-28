package com.jorge.biblioteca.service;

import com.jorge.biblioteca.dto.AutorResponse;
import com.jorge.biblioteca.dto.LivroRequest;
import com.jorge.biblioteca.dto.LivroResponse;
import com.jorge.biblioteca.exception.RecursoNaoEncontradoException;
import com.jorge.biblioteca.model.Autor;
import com.jorge.biblioteca.model.Livro;
import com.jorge.biblioteca.repository.AutorRepository;
import com.jorge.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository repository;
    private final AutorRepository autorRepository;

    public LivroService(LivroRepository repository, AutorRepository autorRepository) {
        this.repository = repository;
        this.autorRepository = autorRepository;
    }

    public LivroResponse criar(LivroRequest request) {
        validar(request);
        Autor autor = buscarAutorOuFalhar(request.autorId());

        Livro livro = new Livro();
        livro.setTitulo(request.titulo());
        livro.setAnoPublicacao(request.anoPublicacao());
        livro.setAutor(autor);

        Livro salvo = repository.save(livro);
        return toResponse(salvo);
    }

    public List<LivroResponse> listar(String titulo, Integer anoPublicacao) {
        return repository.buscarComFiltros(titulo, anoPublicacao).stream().map(this::toResponse).toList();
    }

    public LivroResponse buscarPorId(Long id) {
        return toResponse(buscarLivroOuFalhar(id));
    }

    public LivroResponse atualizar(Long id, LivroRequest request) {
        validar(request);
        Autor autor = buscarAutorOuFalhar(request.autorId());

        Livro livro = buscarLivroOuFalhar(id);
        livro.setTitulo(request.titulo());
        livro.setAnoPublicacao(request.anoPublicacao());
        livro.setAutor(autor);

        Livro atualizado = repository.save(livro);
        return toResponse(atualizado);
    }

    public void excluir(Long id) {
        Livro livro = buscarLivroOuFalhar(id);
        repository.delete(livro);
    }

    public List<LivroResponse> listarPorAutor(Long autorId) {
        buscarAutorOuFalhar(autorId);
        return repository.findByAutorId(autorId).stream().map(this::toResponse).toList();
    }

    private void validar(LivroRequest request) {
        if (request.titulo() == null || request.titulo().isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório");
        }
        if (request.anoPublicacao() == null || request.anoPublicacao() <= 0) {
            throw new IllegalArgumentException("O ano de publicação é obrigatório e deve ser válido");
        }
        if (request.autorId() == null) {
            throw new IllegalArgumentException("O autor é obrigatório");
        }
    }

    private Livro buscarLivroOuFalhar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado com id " + id));
    }

    private Autor buscarAutorOuFalhar(Long autorId) {
        return autorRepository.findById(autorId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado com id " + autorId));
    }

    private LivroResponse toResponse(Livro livro) {
        Autor autor = livro.getAutor();
        AutorResponse autorResponse = new AutorResponse(autor.getId(), autor.getNome(), autor.getNacionalidade());
        return new LivroResponse(livro.getId(), livro.getTitulo(), livro.getAnoPublicacao(), autorResponse);
    }
}
