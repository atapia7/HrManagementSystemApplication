package com.upc.hrsystem.infrastructure.DTOs.Notification;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateNotificationRequest {
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotBlank(message = "Subject is required")
    @Size(max = 200, message = "Subject must not exceed 200 characters")
    private String subject;
    
    @NotBlank(message = "Message is required")
    @Size(max = 5000, message = "Message must not exceed 5000 characters")
    private String message;
    
    @NotNull(message = "Notification type is required")
    private NotificationType notificationType;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime sentDate;
    
    private boolean isEmailSent;
    
    private Long relatedEntityId;
    
    @Size(max = 100, message = "Related entity type must not exceed 100 characters")
    private String relatedEntityType;
}
