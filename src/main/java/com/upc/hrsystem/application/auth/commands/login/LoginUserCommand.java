package com.upc.hrsystem.application.auth.commands.login;

import io.github.jkratz55.mediator.core.Request;


public record LoginUserCommand(
        String email,
        String password
) implements Request<AuthenticationResult> { }
