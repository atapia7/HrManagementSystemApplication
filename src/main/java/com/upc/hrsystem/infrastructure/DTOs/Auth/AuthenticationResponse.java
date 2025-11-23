package com.upc.hrsystem.infrastructure.DTOs.Auth;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthenticationResponse {
    private String token;
    private String refreshToken;
    private String type = "Bearer";
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime issuedAt;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime expiresAt;
    
    private Long userId;
    private String email;
    private String firstName;
    private String lastName;
    private Set<Role> roles;
}