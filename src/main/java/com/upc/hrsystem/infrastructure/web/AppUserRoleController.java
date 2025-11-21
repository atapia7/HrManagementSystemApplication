package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.AppUserRole.Command.CreateAppUserRoleCommand;
import com.upc.hrsystem.application.AppUserRole.Command.DeleteAppUserRoleCommand;
import com.upc.hrsystem.application.AppUserRole.Command.UpdateAppUserRoleCommand;
import com.upc.hrsystem.application.AppUserRole.CreateAppUserRoleCommandHandler;
import com.upc.hrsystem.application.AppUserRole.DeleteAppUserRoleCommandHandler;
import com.upc.hrsystem.application.AppUserRole.Query.GetAppUserRoleQueryHandler;
import com.upc.hrsystem.application.AppUserRole.UpdateAppUserRoleCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.AppUserRole.AppUserRoleResponse;
import com.upc.hrsystem.infrastructure.DTOs.AppUserRole.CreateAppUserRoleRequest;
import com.upc.hrsystem.infrastructure.DTOs.AppUserRole.UpdateAppUserRoleRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/app-user-roles")
@RequiredArgsConstructor
@Validated
public class AppUserRoleController {
    private final CreateAppUserRoleCommandHandler createHandler;
    private final UpdateAppUserRoleCommandHandler updateHandler;
    private final DeleteAppUserRoleCommandHandler deleteHandler;
    private final GetAppUserRoleQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateAppUserRoleRequest request) {
        CreateAppUserRoleCommand command = CreateAppUserRoleCommand.builder()
                .appUserRoleId(request.getAppUserRoleId())
                .appUserId(request.getAppUserId())
                .appRoleId(request.getAppRoleId())
                .build();

        Long appUserRoleId = createHandler.handle(command);

        return ApiResponse.created(appUserRoleId, "AppUserRole created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateAppUserRoleRequest request) {
        UpdateAppUserRoleCommand command = UpdateAppUserRoleCommand.builder()
                .appUserRoleId(id)
                .appUserRoleIdValue(request.getAppUserRoleId())
                .appRoleId(request.getAppRoleId())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppUserRoleResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(AppUserRoleResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("AppUserRole with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AppUserRoleResponse>>> getAll() {
        List<AppUserRoleResponse> appUserRoles = queryHandler.findAll()
                .stream()
                .map(AppUserRoleResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(appUserRoles);
    }

    @GetMapping("/user/{appUserId}")
    public ResponseEntity<ApiResponse<List<AppUserRoleResponse>>> getByUser(@PathVariable Long appUserId) {
        List<AppUserRoleResponse> appUserRoles = queryHandler.findByAppUserId(appUserId)
                .stream()
                .map(AppUserRoleResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(appUserRoles);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteAppUserRoleCommand command = new DeleteAppUserRoleCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

