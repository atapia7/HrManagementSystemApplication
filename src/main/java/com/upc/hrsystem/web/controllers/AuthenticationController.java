package com.upc.hrsystem.web.controllers;

import com.upc.hrsystem.application.auth.commands.login.LoginUserCommand;
import com.upc.hrsystem.application.auth.commands.register.RegisterUserCommand;
import com.upc.hrsystem.application.auth.commands.login.AuthenticationResult;
import com.upc.hrsystem.web.dto.auth.AuthenticationResponse;
import com.upc.hrsystem.web.dto.auth.LoginRequest;
import com.upc.hrsystem.web.response.ApiResponse;
import com.upc.hrsystem.web.dto.auth.RegisterUserRequest;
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
    private final Mediator mediator;
    private final AuthMapper authMapper;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> register(@Valid @RequestBody RegisterUserRequest request) {

        RegisterUserCommand command = authMapper.toCommand(request);
        String result = mediator.dispatch(command);

        return ApiResponse.ok(result);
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
