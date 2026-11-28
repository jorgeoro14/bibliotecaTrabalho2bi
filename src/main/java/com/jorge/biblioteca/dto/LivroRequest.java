package com.jorge.biblioteca.dto;

public record LivroRequest(String titulo, Integer anoPublicacao, Long autorId) {
}
