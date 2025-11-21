package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.NotificationType;
import jakarta.persistence.*; 
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications", indexes = {
    @Index(name = "idx_notification_user", columnList = "userId"),
    @Index(name = "idx_notification_type", columnList = "notificationType"),
    @Index(name = "idx_notification_read", columnList = "isRead"),
    @Index(name = "idx_notification_sent", columnList = "sentDate")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    private AppUser user;

    @Column(nullable = false, length = 200)
    private String subject;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private NotificationType not ificationType;

    @Column(nullable = false)
    private LocalDateTime sentDate;

    @Column(nullable = false)
    private boolean isEmailSent;

    @Column
    private LocalDateTime readDate;

    @Column(nullable = false)
    private boolean isRead;

    @Column
    private Long relatedEntityId;

    @Column(length = 100)
    private String relatedEntityType;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Notification(AppUser user, String subject, String message,
                        NotificationType notificationType, LocalDateTime sentDate,
                        boolean isEmailSent, Long relatedEntityId, String relatedEntityType) {
        this.user = user;
        this.subject = subject;
        this.message = message;
        this.notificationType = notificationType;
        this.sentDate = sentDate;
        this.isEmailSent = isEmailSent;
        this.isRead = false;
        this.relatedEntityId = relatedEntityId;
        this.relatedEntityType = relatedEntityType;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        this.readDate = null;
    }

    public static Notification create(AppUser user, String subject, String message,
                                     NotificationType notificationType, LocalDateTime sentDate,
                                     boolean isEmailSent, Long relatedEntityId,
                                     String relatedEntityType) {
        if (user == null) {
            throw new IllegalArgumentException("User is required");
        }
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject is required");
        }
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Message is required");
        }
        if (notificationType == null) {
            throw new IllegalArgumentException("NotificationType is required");
        }
        if (sentDate == null) {
            sentDate = LocalDateTime.now();
        }
        return new Notification(user, subject, message, notificationType, sentDate,
                              isEmailSent, relatedEntityId, relatedEntityType);
    }

    public void update(String subject, String message, NotificationType notificationType,
                      boolean isEmailSent, Long relatedEntityId, String relatedEntityType) {
        if (subject != null && !subject.trim().isEmpty()) {
            this.subject = subject;
        }
        if (message != null && !message.trim().isEmpty()) {
            this.message = message;
        }
        if (notificationType != null) {
            this.notificationType = notificationType;
        }
        this.isEmailSent = isEmailSent;
        
        if (relatedEntityId != null) {
            this.relatedEntityId = relatedEntityId;
        }
        if (relatedEntityType != null) {
            this.relatedEntityType = relatedEntityType;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsRead() {
        this.isRead = true;
        this.readDate = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsUnread() {
        this.isRead = false;
        this.readDate = null;
        this.updatedAt = LocalDateTime.now();
    }
}