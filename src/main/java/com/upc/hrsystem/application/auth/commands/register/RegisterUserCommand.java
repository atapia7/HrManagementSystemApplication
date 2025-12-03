package com.upc.hrsystem.application.auth.commands.register;

import com.upc.hrsystem.domain.enums.Gender;
import io.github.jkratz55.mediator.core.Request;

public record RegisterUserCommand(
        String email,
        String password,
        String firstName,
        String lastName,
        Gender gender,
        String identifier,
        String phone
) implements Request<String> { }