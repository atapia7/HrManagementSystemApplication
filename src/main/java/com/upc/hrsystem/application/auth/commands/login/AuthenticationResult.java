package com.upc.hrsystem.application.auth.commands.login;

import com.upc.hrsystem.domain.enums.Role;

import java.time.LocalDateTime;
import java.util.Set;

public record AuthenticationResult(
        String token,
        String refreshToken,
        LocalDateTime issuedAt,
        LocalDateTime expiresAt,
        Long userId,
        String email,
        String firstName,
        String lastName,
        Set<Role> roles
) {}
