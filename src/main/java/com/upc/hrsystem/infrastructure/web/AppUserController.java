package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.AppUser.Command.CreateAppUserCommand;
import com.upc.hrsystem.application.AppUser.Command.CreateAppUserCommandHandler;
import com.upc.hrsystem.application.AppUser.Command.UpdateAppUserCommand;
import com.upc.hrsystem.application.AppUser.Command.UpdateAppUserCommandHandler;
import com.upc.hrsystem.application.AppUser.Query.GetAppUserQueryHandler;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserResponse;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.CreateAppUserRequest;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.UpdateAppUserRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/app-users")
@RequiredArgsConstructor
@Validated
public class AppUserController {
    private final CreateAppUserCommandHandler createHandler;
    private final UpdateAppUserCommandHandler updateHandler;
    private final GetAppUserQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<Long> create(@Validated @RequestBody CreateAppUserRequest request) {
        CreateAppUserCommand command = CreateAppUserCommand.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .username(request.getUsername())
                .password(request.getPassword())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .gender(request.getGender())
                .birthDate(request.getBirthDate())
                .address(request.getAddress())
                .identificationNumber(request.getIdentificationNumber())
                .build();

        Long userId = createHandler.handle(command);
        return ResponseEntity.status(CREATED).body(userId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody UpdateAppUserRequest request) {
        UpdateAppUserCommand command = UpdateAppUserCommand.builder()
                .userId(id)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .gender(request.getGender())
                .birthDate(request.getBirthDate())
                .identificationNumber(request.getIdentificationNumber())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .build();

        updateHandler.handle(command);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppUserResponse> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(user -> ResponseEntity.ok(AppUserResponse.from(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<AppUserResponse>> getAll() {
        List<AppUserResponse> users = queryHandler.findAll()
                .stream()
                .map(AppUserResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }
}
