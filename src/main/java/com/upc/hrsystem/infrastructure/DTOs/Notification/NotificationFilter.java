package com.upc.hrsystem.infrastructure.DTOs.Notification;

import com.upc.hrsystem.domain.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationFilter {
    private Long userId;
    private NotificationType notificationType;
    private Boolean isRead;
    private Boolean isEmailSent;
    private LocalDateTime sentAfter;
    private LocalDateTime sentBefore;
    private String relatedEntityType;
}
