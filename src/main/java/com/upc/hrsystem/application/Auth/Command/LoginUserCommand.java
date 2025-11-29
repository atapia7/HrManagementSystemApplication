package com.upc.hrsystem.application.Auth.Command;

import com.upc.hrsystem.web.dto.Auth.AuthenticationResponse;
import io.github.jkratz55.mediator.core.Request;
import lombok.Value;

@Value
public class LoginUserCommand implements Request<AuthenticationResponse> {
    String email;
    String password;
}
