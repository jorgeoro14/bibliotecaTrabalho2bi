package com.jorge.biblioteca.config;

import com.jorge.biblioteca.model.Perfil;
import com.jorge.biblioteca.model.Usuario;
import com.jorge.biblioteca.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInicialConfig {

    @Bean
    public CommandLineRunner criarAdminInicial(UsuarioRepository repository,
                                                PasswordEncoder passwordEncoder,
                                                @Value("${app.admin.login}") String adminLogin,
                                                @Value("${app.admin.senha}") String adminSenha) {
        return args -> {
            if (adminLogin.isBlank() || adminSenha.isBlank()) {
                return;
            }
            if (repository.existsByLogin(adminLogin)) {
                return;
            }
            Usuario admin = new Usuario();
            admin.setLogin(adminLogin);
            admin.setSenha(passwordEncoder.encode(adminSenha));
            admin.setPerfil(Perfil.ADMIN);
            repository.save(admin);
        };
    }
}
