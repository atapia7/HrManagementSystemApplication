package com.upc.hrsystem.application.Auth;

import com.upc.hrsystem.application.Auth.Command.LoginUserCommand;
import com.upc.hrsystem.application.Auth.Common.AuthenticationResult;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.infrastructure.config.security.JwtTokenProvider;
import io.github.jkratz55.mediator.core.RequestHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
@RequiredArgsConstructor
public class LoginUserCommandHandler implements RequestHandler<LoginUserCommand, AuthenticationResult> {
    private final AuthenticationManager authenticationManager;
    private final AppUserRepository appUserRepository;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public AuthenticationResult handle(LoginUserCommand cmd) {
        // Autenticar usuario
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        cmd.email(),
                        cmd.password()
                )
        );
        // Obtener usuario
        AppUser user = appUserRepository.findByEmail(cmd.email())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        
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

        return new AuthenticationResult(
                token,
                refreshToken,
                issuedAt,
                expiresAt,
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getRoles()
        );
    }
}