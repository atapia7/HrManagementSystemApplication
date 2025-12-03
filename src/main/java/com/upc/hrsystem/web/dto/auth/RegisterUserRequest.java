package com.upc.hrsystem.web.dto.auth;

import com.upc.hrsystem.domain.enums.Gender;

public record RegisterUserRequest(
        String email,
        String password,
        String firstName,
        String lastName,
        Gender gender,
        String identifier,
        String phone
) {}
