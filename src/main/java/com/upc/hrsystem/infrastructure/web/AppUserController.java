package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.AppUser.Command.CreateAppUserCommand;
import com.upc.hrsystem.application.AppUser.Command.DeleteAppUserCommand;
import com.upc.hrsystem.application.AppUser.Command.UpdateAppUserCommand;
import com.upc.hrsystem.application.AppUser.CreateAppUserCommandHandler;
import com.upc.hrsystem.application.AppUser.DeleteAppUserCommandHandler;
import com.upc.hrsystem.application.AppUser.Query.GetAppUserQueryHandler;
import com.upc.hrsystem.application.AppUser.UpdateAppUserCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserFilter;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.AppUserResponse;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.CreateAppUserRequest;
import com.upc.hrsystem.infrastructure.DTOs.AppUser.UpdateAppUserRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class AppUserController {
    private final CreateAppUserCommandHandler createHandler;
    private final UpdateAppUserCommandHandler updateHandler;
    private final DeleteAppUserCommandHandler deleteHandler;
    private final GetAppUserQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateAppUserRequest request) {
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
                .bio(request.getBio())
                .roles(request.getRoles())
                .build();

        Long userId = createHandler.handle(command);

        return ApiResponse.created(userId, "User created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateAppUserRequest request) {
        UpdateAppUserCommand command = UpdateAppUserCommand.builder()
                .userId(id)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phoneNumber(request.getPhoneNumber())
                .gender(request.getGender())
                .birthDate(request.getBirthDate())
                .address(request.getAddress())
                .identificationNumber(request.getIdentificationNumber())
                .bio(request.getBio())
                .profilePicturePath(request.getProfilePicturePath())
                .enabled(request.getEnabled())
                .roles(request.getRoles())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppUserResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(AppUserResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("User with id " + id + " not found"));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<AppUserResponse>> getByEmail(@PathVariable String email) {
        return queryHandler.findByEmail(email)
                .map(AppUserResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("User with email " + email + " not found"));
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<ApiResponse<AppUserResponse>> getByUsername(@PathVariable String username) {
        return queryHandler.findByUsername(username)
                .map(AppUserResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("User with username " + username + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AppUserResponse>>> getAll(@ModelAttribute AppUserFilter filter) {
        List<AppUserResponse> users = queryHandler.findAll(filter)
                .stream()
                .map(AppUserResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(users);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteAppUserCommand command = new DeleteAppUserCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
