package com.upc.hrsystem.application.Notification.Command;

import com.upc.hrsystem.domain.enums.NotificationType;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UpdateNotificationCommand {
    Long notificationId;
    String subject;
    String message;
    NotificationType notificationType;
    Boolean isEmailSent;
    Boolean isRead;
    Long relatedEntityId;
    String relatedEntityType;
}

