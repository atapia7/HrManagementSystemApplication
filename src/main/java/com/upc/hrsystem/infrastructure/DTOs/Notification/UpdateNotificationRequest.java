package com.upc.hrsystem.infrastructure.DTOs.Notification;

import com.upc.hrsystem.domain.enums.NotificationType;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateNotificationRequest {
    
    @Size(max = 200, message = "Subject must not exceed 200 characters")
    private String subject;
    
    @Size(max = 5000, message = "Message must not exceed 5000 characters")
    private String message;
    
    private NotificationType notificationType;
    
    private boolean isEmailSent;
    
    private Long relatedEntityId;
    
    @Size(max = 100, message = "Related entity type must not exceed 100 characters")
    private String relatedEntityType;
}
