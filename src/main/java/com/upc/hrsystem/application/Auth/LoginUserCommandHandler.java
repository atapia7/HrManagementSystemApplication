package com.upc.hrsystem.application.Auth;

import com.upc.hrsystem.application.Auth.Command.LoginUserCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.infrastructure.DTOs.Auth.AuthenticationResponse;
import com.upc.hrsystem.infrastructure.config.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
@RequiredArgsConstructor
public class LoginUserCommandHandler {
    private final AuthenticationManager authenticationManager;
    private final AppUserRepository appUserRepository;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthenticationResponse handle(LoginUserCommand cmd) {
        // Autenticar usuario
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        cmd.getEmail(),
                        cmd.getPassword()
                )
        );
        // Obtener usuario
        AppUser user = appUserRepository.findByEmail(cmd.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setLastLoginAt(LocalDateTime.now());
        appUserRepository.save(user);

        // Generar tokens
        String token = jwtTokenProvider.generateToken(user);
        String refreshToken = jwtTokenProvider.generateRefreshToken(user);
        
        // Obtener fechas del token
        LocalDateTime issuedAt = LocalDateTime.ofInstant(
                jwtTokenProvider.getIssuedAtFromToken(token).toInstant(), 
                ZoneId.systemDefault()
        );
        LocalDateTime expiresAt = LocalDateTime.ofInstant(
                jwtTokenProvider.getExpiresAtFromToken(token).toInstant(), 
                ZoneId.systemDefault()
        );
        
        return AuthenticationResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .type("Bearer")
                .issuedAt(issuedAt)
                .expiresAt(expiresAt)
                .userId(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .roles(user.getRoles())
                .build();
    }
}