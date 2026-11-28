package com.jorge.biblioteca.service;

import com.jorge.biblioteca.dto.UsuarioRequest;
import com.jorge.biblioteca.dto.UsuarioResponse;
import com.jorge.biblioteca.model.Perfil;
import com.jorge.biblioteca.model.Usuario;
import com.jorge.biblioteca.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse cadastrar(UsuarioRequest request) {
        if (request.login() == null || request.login().isBlank()) {
            throw new IllegalArgumentException("O login é obrigatório");
        }
        if (request.senha() == null || request.senha().isBlank()) {
            throw new IllegalArgumentException("A senha é obrigatória");
        }
        if (repository.existsByLogin(request.login())) {
            throw new IllegalArgumentException("Já existe um usuário com esse login");
        }

        Usuario usuario = new Usuario();
        usuario.setLogin(request.login());
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        usuario.setPerfil(Perfil.COMUM);

        Usuario salvo = repository.save(usuario);
        return toResponse(salvo);
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getLogin(), usuario.getPerfil());
    }
}
