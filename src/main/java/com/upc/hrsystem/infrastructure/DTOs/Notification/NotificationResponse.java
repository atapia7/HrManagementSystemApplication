package com.upc.hrsystem.infrastructure.DTOs.Notification;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponse {
    private Long id;
    private Long userId;
    private String userName;
    private String subject;
    private String message;
    private NotificationType notificationType;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime sentDate;
    
    private String sentDateFormatted;
    private boolean isEmailSent;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime readDate;
    
    private String readDateFormatted;
    private boolean isRead;
    private Long relatedEntityId;
    private String relatedEntityType;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
    
    private String createdAtFormatted;
    private String updatedAtFormatted;

    public static NotificationResponse fromEntity(Notification entity) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        return NotificationResponse.builder()
                .id(entity.getId())
                .userId(entity.getUser().getId())
                .userName(entity.getUser().getFirstName() + " " + entity.getUser().getLastName())
                .subject(entity.getSubject())
                .message(entity.getMessage())
                .notificationType(entity.getNotificationType())
                .sentDate(entity.getSentDate())
                .sentDateFormatted(entity.getSentDate() != null ? 
                        entity.getSentDate().format(formatter) : null)
                .isEmailSent(entity.isEmailSent())
                .readDate(entity.getReadDate())
                .readDateFormatted(entity.getReadDate() != null ? 
                        entity.getReadDate().format(formatter) : null)
                .isRead(entity.isRead())
                .relatedEntityId(entity.getRelatedEntityId())
                .relatedEntityType(entity.getRelatedEntityType())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .createdAtFormatted(entity.getCreatedAt() != null ? 
                        entity.getCreatedAt().format(formatter) : null)
                .updatedAtFormatted(entity.getUpdatedAt() != null ? 
                        entity.getUpdatedAt().format(formatter) : null)
                .build();
    }
}
