
package com.rentadmin.config;

import com.rentadmin.entity.Usuario;
import com.rentadmin.enums.Rol;
import com.rentadmin.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}")
    private String username;

    @Value("${app.admin.password}")
    private String password;

    @Override
    public void run(String... args) {

        if (repository.existsByUsername(username)) {
            return;
        }

        if (password.isBlank()) {
            return;
        }

        Usuario usuario = new Usuario();

        usuario.setUsername(username);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setNombres("Administrador");
        usuario.setRol(Rol.ADMIN);
        usuario.setActivo(true);

        repository.save(usuario);

        System.out.println("Administrador creado correctamente");
    }
}
