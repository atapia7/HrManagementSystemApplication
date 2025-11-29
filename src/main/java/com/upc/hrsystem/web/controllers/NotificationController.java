package com.upc.hrsystem.web.controllers;

import com.upc.hrsystem.application.Notification.*;
import com.upc.hrsystem.application.Notification.Command.*;
import com.upc.hrsystem.application.Notification.Query.GetNotificationQueryHandler;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.enums.NotificationType;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import com.upc.hrsystem.web.dto.Notification.CreateNotificationRequest;
import com.upc.hrsystem.web.dto.Notification.NotificationFilter;
import com.upc.hrsystem.web.dto.Notification.NotificationResponse;
import com.upc.hrsystem.web.dto.Notification.UpdateNotificationRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final CreateNotificationCommandHandler createHandler;
    private final UpdateNotificationCommandHandler updateHandler;
    private final DeleteNotificationCommandHandler deleteHandler;
    private final MarkAsReadCommandHandler markAsReadHandler;
    private final MarkAsUnreadCommandHandler markAsUnreadHandler;
    private final GetNotificationQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> create(
            @Valid @RequestBody CreateNotificationRequest request) {
        CreateNotificationCommand command = CreateNotificationCommand.builder()
                .userId(request.getUserId())
                .subject(request.getSubject())
                .message(request.getMessage())
                .notificationType(request.getNotificationType())
                .sentDate(request.getSentDate())
                .isEmailSent(request.isEmailSent())
                .relatedEntityId(request.getRelatedEntityId())
                .relatedEntityType(request.getRelatedEntityType())
                .build();

        Notification notification = createHandler.handle(command);
        return ApiResponse.ok("Notification created successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NotificationResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(notification -> ApiResponse.ok(NotificationResponse.fromEntity(notification)))
                .orElse(ApiResponse.notFound("Notification not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getAll(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String notificationType,
            @RequestParam(required = false) Boolean isRead,
            @RequestParam(required = false) Boolean isEmailSent,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime sentAfter,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime sentBefore,
            @RequestParam(required = false) String relatedEntityType) {

        NotificationFilter filter = NotificationFilter.builder()
                .userId(userId)
                .notificationType(notificationType != null ? NotificationType.valueOf(notificationType) : null)
                .isRead(isRead)
                .isEmailSent(isEmailSent)
                .sentAfter(sentAfter)
                .sentBefore(sentBefore)
                .relatedEntityType(relatedEntityType)
                .build();

        List<NotificationResponse> notifications = queryHandler.findAll(filter).stream()
                .map(NotificationResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(notifications);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getByUserId(
            @PathVariable Long userId) {
        List<NotificationResponse> notifications = queryHandler.findByUserId(userId).stream()
                .map(NotificationResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(notifications);
    }

    @GetMapping("/user/{userId}/unread")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getUnreadByUserId(
            @PathVariable Long userId) {
        List<NotificationResponse> notifications = queryHandler.findUnreadByUserId(userId).stream()
                .map(NotificationResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(notifications);
    }

    @GetMapping("/type/{notificationType}")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getByNotificationType(
            @PathVariable String notificationType) {
        List<NotificationResponse> notifications = queryHandler
                .findByNotificationType(NotificationType.valueOf(notificationType)).stream()
                .map(NotificationResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(notifications);
    }

    @GetMapping("/read")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getByIsRead(
            @RequestParam(defaultValue = "true") Boolean isRead) {
        List<NotificationResponse> notifications = queryHandler.findByIsRead(isRead).stream()
                .map(NotificationResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(notifications);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateNotificationRequest request) {
        UpdateNotificationCommand command = UpdateNotificationCommand.builder()
                .id(id)
                .subject(request.getSubject())
                .message(request.getMessage())
                .notificationType(request.getNotificationType())
                .isEmailSent(request.isEmailSent())
                .relatedEntityId(request.getRelatedEntityId())
                .relatedEntityType(request.getRelatedEntityType())
                .build();

        updateHandler.handle(command);
        return ApiResponse.ok("Notification updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        deleteHandler.handle(new DeleteNotificationCommand(id));
        return ApiResponse.ok("Notification deleted successfully");
    }

    // Special endpoints
    @PostMapping("/{id}/mark-as-read")
    public ResponseEntity<ApiResponse<String>> markAsRead(@PathVariable Long id) {
        markAsReadHandler.handle(new MarkAsReadCommand(id));
        return ApiResponse.ok("Notification marked as read");
    }

    @PostMapping("/{id}/mark-as-unread")
    public ResponseEntity<ApiResponse<String>> markAsUnread(@PathVariable Long id) {
        markAsUnreadHandler.handle(new MarkAsUnreadCommand(id));
        return ApiResponse.ok("Notification marked as unread");
    }
}
