package com.upc.hrsystem.application.Notification.Command;

import com.upc.hrsystem.domain.enums.NotificationType;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UpdateNotificationCommand {
    Long id;
    String subject;
    String message;
    NotificationType notificationType;
    boolean isEmailSent;
    Long relatedEntityId;
    String relatedEntityType;
}
