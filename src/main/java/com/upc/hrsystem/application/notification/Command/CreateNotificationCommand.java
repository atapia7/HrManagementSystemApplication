package com.upc.hrsystem.application.notification.Command;

import com.upc.hrsystem.domain.enums.NotificationType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CreateNotificationCommand {
    Long userId;
    String subject;
    String message;
    NotificationType notificationType;
    LocalDateTime sentDate;
    boolean isEmailSent;
    Long relatedEntityId;
    String relatedEntityType;
}
