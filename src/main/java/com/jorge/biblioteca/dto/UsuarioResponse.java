package com.jorge.biblioteca.dto;

import com.jorge.biblioteca.model.Perfil;

public record UsuarioResponse(Long id, String login, Perfil perfil) {
}
