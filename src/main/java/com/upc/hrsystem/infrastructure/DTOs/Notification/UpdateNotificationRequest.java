package com.upc.hrsystem.infrastructure.DTOs.Notification;

import com.upc.hrsystem.domain.enums.NotificationType;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateNotificationRequest {

    @Size(max = 200, message = "El asunto no puede exceder los 200 caracteres")
    private String subject;

    private String message;

    private NotificationType notificationType;

    private Boolean isEmailSent;

    private Boolean isRead;

    private Long relatedEntityId;

    @Size(max = 100, message = "El tipo de entidad relacionada no puede exceder los 100 caracteres")
    private String relatedEntityType;
}

