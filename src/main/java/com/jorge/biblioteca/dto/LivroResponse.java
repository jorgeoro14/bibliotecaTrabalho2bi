package com.jorge.biblioteca.dto;

public record LivroResponse(Long id, String titulo, Integer anoPublicacao, AutorResponse autor) {
}
