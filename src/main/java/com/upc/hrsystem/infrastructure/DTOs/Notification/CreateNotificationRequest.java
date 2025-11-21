package com.upc.hrsystem.infrastructure.DTOs.Notification;

import com.upc.hrsystem.domain.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateNotificationRequest {

    @NotNull(message = "El usuario es requerido")
    private Long userId;

    @NotBlank(message = "El asunto no puede estar vacío")
    @Size(max = 200, message = "El asunto no puede exceder los 200 caracteres")
    private String subject;

    @NotBlank(message = "El mensaje no puede estar vacío")
    private String message;

    @NotNull(message = "El tipo de notificación es requerido")
    private NotificationType notificationType;

    private LocalDateTime sentDate;

    private Boolean isEmailSent;

    private Long relatedEntityId;

    @Size(max = 100, message = "El tipo de entidad relacionada no puede exceder los 100 caracteres")
    private String relatedEntityType;
}

