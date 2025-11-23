package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Auth.Command.LoginUserCommand;
import com.upc.hrsystem.application.Auth.Command.RegisterUserCommand;
import com.upc.hrsystem.application.Auth.LoginUserCommandHandler;
import com.upc.hrsystem.application.Auth.RegisterUserCommandHandler;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.infrastructure.DTOs.Auth.AuthenticationResponse;
import com.upc.hrsystem.infrastructure.DTOs.Auth.LoginRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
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
        LoginUserCommand cmd =new LoginUserCommand(
                req.getUsername(),
                req.getPassword()
        );
        AuthenticationResponse resp = loginUserCommandHandler.handle(cmd);
        return ApiResponse.ok(resp,"Login/JWT Successful");
    }


}
