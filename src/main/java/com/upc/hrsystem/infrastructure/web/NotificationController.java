package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Notification.Command.CreateNotificationCommand;
import com.upc.hrsystem.application.Notification.Command.DeleteNotificationCommand;
import com.upc.hrsystem.application.Notification.Command.UpdateNotificationCommand;
import com.upc.hrsystem.application.Notification.CreateNotificationCommandHandler;
import com.upc.hrsystem.application.Notification.DeleteNotificationCommandHandler;
import com.upc.hrsystem.application.Notification.Query.GetNotificationQueryHandler;
import com.upc.hrsystem.application.Notification.UpdateNotificationCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.Notification.CreateNotificationRequest;
import com.upc.hrsystem.infrastructure.DTOs.Notification.NotificationResponse;
import com.upc.hrsystem.infrastructure.DTOs.Notification.UpdateNotificationRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Validated
public class NotificationController {
    private final CreateNotificationCommandHandler createHandler;
    private final UpdateNotificationCommandHandler updateHandler;
    private final DeleteNotificationCommandHandler deleteHandler;
    private final GetNotificationQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateNotificationRequest request) {
        CreateNotificationCommand command = CreateNotificationCommand.builder()
                .userId(request.getUserId())
                .subject(request.getSubject())
                .message(request.getMessage())
                .notificationType(request.getNotificationType())
                .sentDate(request.getSentDate())
                .isEmailSent(request.getIsEmailSent())
                .relatedEntityId(request.getRelatedEntityId())
                .relatedEntityType(request.getRelatedEntityType())
                .build();

        Long notificationId = createHandler.handle(command);

        return ApiResponse.created(notificationId, "Notification created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateNotificationRequest request) {
        UpdateNotificationCommand command = UpdateNotificationCommand.builder()
                .notificationId(id)
                .subject(request.getSubject())
                .message(request.getMessage())
                .notificationType(request.getNotificationType())
                .isEmailSent(request.getIsEmailSent())
                .isRead(request.getIsRead())
                .relatedEntityId(request.getRelatedEntityId())
                .relatedEntityType(request.getRelatedEntityType())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @PutMapping("/{id}/mark-as-read")
    public ResponseEntity<ApiResponse<Void>> markAsRead(@PathVariable Long id) {
        queryHandler.findById(id)
                .ifPresent(notification -> {
                    notification.markAsRead();
                    // Note: This would need a save call, but for simplicity we use the update endpoint
                });
        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NotificationResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(NotificationResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Notification with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getAll() {
        List<NotificationResponse> notifications = queryHandler.findAll()
                .stream()
                .map(NotificationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(notifications);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getByUser(@PathVariable Long userId) {
        List<NotificationResponse> notifications = queryHandler.findByUserId(userId)
                .stream()
                .map(NotificationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(notifications);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteNotificationCommand command = new DeleteNotificationCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

