package com.upc.hrsystem.web.dto.Auth;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.enums.Role;

import java.time.LocalDateTime;
import java.util.Set;

public record AuthenticationResponse(

        String token,
        String refreshToken,
        String type,

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime issuedAt,

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime expiresAt,

        Long userId,
        String email,
        String firstName,
        String lastName,
        Set<Role> roles

) {}