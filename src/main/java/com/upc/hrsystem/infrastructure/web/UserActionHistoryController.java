package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.UserActionHistory.Command.CreateUserActionHistoryCommand;
import com.upc.hrsystem.application.UserActionHistory.Command.DeleteUserActionHistoryCommand;
import com.upc.hrsystem.application.UserActionHistory.Command.UpdateUserActionHistoryCommand;
import com.upc.hrsystem.application.UserActionHistory.CreateUserActionHistoryCommandHandler;
import com.upc.hrsystem.application.UserActionHistory.DeleteUserActionHistoryCommandHandler;
import com.upc.hrsystem.application.UserActionHistory.Query.GetUserActionHistoryQueryHandler;
import com.upc.hrsystem.application.UserActionHistory.UpdateUserActionHistoryCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.UserActionHistory.CreateUserActionHistoryRequest;
import com.upc.hrsystem.infrastructure.DTOs.UserActionHistory.UpdateUserActionHistoryRequest;
import com.upc.hrsystem.infrastructure.DTOs.UserActionHistory.UserActionHistoryResponse;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user-action-histories")
@RequiredArgsConstructor
@Validated
public class UserActionHistoryController {
    private final CreateUserActionHistoryCommandHandler createHandler;
    private final UpdateUserActionHistoryCommandHandler updateHandler;
    private final DeleteUserActionHistoryCommandHandler deleteHandler;
    private final GetUserActionHistoryQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateUserActionHistoryRequest request) {
        CreateUserActionHistoryCommand command = CreateUserActionHistoryCommand.builder()
                .userId(request.getUserId())
                .actionType(request.getActionType())
                .entityType(request.getEntityType())
                .entityId(request.getEntityId())
                .description(request.getDescription())
                .oldValues(request.getOldValues())
                .newValues(request.getNewValues())
                .actionDate(request.getActionDate())
                .ipAddress(request.getIpAddress())
                .build();

        Long historyId = createHandler.handle(command);

        return ApiResponse.created(historyId, "UserActionHistory created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateUserActionHistoryRequest request) {
        UpdateUserActionHistoryCommand command = UpdateUserActionHistoryCommand.builder()
                .userActionHistoryId(id)
                .description(request.getDescription())
                .oldValues(request.getOldValues())
                .newValues(request.getNewValues())
                .ipAddress(request.getIpAddress())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserActionHistoryResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(UserActionHistoryResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("UserActionHistory with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserActionHistoryResponse>>> getAll() {
        List<UserActionHistoryResponse> histories = queryHandler.findAll()
                .stream()
                .map(UserActionHistoryResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(histories);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<UserActionHistoryResponse>>> getByUser(@PathVariable Long userId) {
        List<UserActionHistoryResponse> histories = queryHandler.findByUserId(userId)
                .stream()
                .map(UserActionHistoryResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(histories);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteUserActionHistoryCommand command = new DeleteUserActionHistoryCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

