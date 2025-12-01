package com.upc.hrsystem.application.Auth.Command;

import com.upc.hrsystem.application.Auth.Common.AuthenticationResult;
import io.github.jkratz55.mediator.core.Request;


public record LoginUserCommand(
        String email,
        String password
) implements Request<AuthenticationResult> { }
