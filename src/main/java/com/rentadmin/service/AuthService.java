
package com.rentadmin.service;

import com.rentadmin.dto.LoginRequest;
import com.rentadmin.dto.LoginResponse;
import com.rentadmin.entity.Usuario;
import com.rentadmin.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final JwtEncoder jwtEncoder;

    @Value("${app.jwt.expiration}")
    private long expiration;

    public LoginResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.username(),
                                request.password()
                        ));

        Usuario usuario = usuarioRepository
                .findByUsername(authentication.getName())
                .orElseThrow();

        Instant ahora = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("rentadmin")
                .issuedAt(ahora)
                .expiresAt(ahora.plusSeconds(expiration))
                .subject(usuario.getUsername())
                .claim("rol", usuario.getRol().name())
                .build();

        JwsHeader header = JwsHeader
                .with(MacAlgorithm.HS256)
                .build();

        String token = jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();

        return new LoginResponse(
                token,
                "Bearer",
                usuario.getUsername(),
                usuario.getNombres(),
                usuario.getRol().name(),
                expiration
        );
    }
}
