package com.upc.hrsystem.web.controllers;

import com.upc.hrsystem.application.Auth.Command.LoginUserCommand;
import com.upc.hrsystem.application.Auth.Command.RegisterUserCommand;
import com.upc.hrsystem.application.Auth.Common.AuthenticationResult;
import com.upc.hrsystem.application.Auth.LoginUserCommandHandler;
import com.upc.hrsystem.application.Auth.RegisterUserCommandHandler;
import com.upc.hrsystem.web.dto.Auth.AuthenticationResponse;
import com.upc.hrsystem.web.dto.Auth.LoginRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import com.upc.hrsystem.web.mapper.AuthMapper;
import io.github.jkratz55.mediator.core.Mediator;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final RegisterUserCommandHandler registerUserCommandHandler;
    private final LoginUserCommandHandler loginUserCommandHandler;
    private final Mediator mediator;
    private final AuthMapper authMapper;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> register(@Valid @RequestBody RegisterUserCommand req) {
        RegisterUserCommand cmd = RegisterUserCommand.builder()
                .email(req.getEmail())
                .password(req.getPassword())
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .gender(req.getGender())
                .identifier(req.getIdentifier())
                .phone(req.getPhone())
                .build();

        String mss = registerUserCommandHandler.handle(cmd);
        return ApiResponse.ok(mss);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> login(
            @Valid @RequestBody LoginRequest req) {

        LoginUserCommand command = authMapper.toCommand(req);
        AuthenticationResult result = mediator.dispatch(command);
        AuthenticationResponse response = authMapper.toResponse(result);

        return ApiResponse.ok(response, "Login/JWT Successful");
    }

}
