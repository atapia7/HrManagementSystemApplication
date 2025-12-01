package com.upc.hrsystem.web.dto.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "username is required")
        @Email(message = "username no valido")
        String username,

        @NotBlank(message = "Password is required")
        String password

) {}
