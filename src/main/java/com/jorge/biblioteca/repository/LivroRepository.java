package com.jorge.biblioteca.repository;

import com.jorge.biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByAutorId(Long autorId);

    @Query("SELECT l FROM Livro l WHERE " +
            "(:titulo IS NULL OR LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))) AND " +
            "(:anoPublicacao IS NULL OR l.anoPublicacao = :anoPublicacao)")
    List<Livro> buscarComFiltros(@Param("titulo") String titulo, @Param("anoPublicacao") Integer anoPublicacao);
}
