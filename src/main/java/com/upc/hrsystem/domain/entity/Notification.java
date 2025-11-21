package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.NotificationType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    private AppUser user;

    @Column(nullable = false, length = 200)
    private String subject;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private NotificationType notificationType;

    @Column(nullable = false)
    private LocalDateTime sentDate;

    @Column(nullable = false)
    private Boolean isEmailSent;

    @Column
    private LocalDateTime readDate;

    @Column
    private Boolean isRead;

    @Column
    private Long relatedEntityId;

    @Column(length = 100)
    private String relatedEntityType;

    private Notification(AppUser user, String subject, String message, NotificationType notificationType, LocalDateTime sentDate, Boolean isEmailSent, Boolean isRead, Long relatedEntityId, String relatedEntityType) {
        this.user = user;
        this.subject = subject;
        this.message = message;
        this.notificationType = notificationType;
        this.sentDate = sentDate;
        this.isEmailSent = isEmailSent;
        this.isRead = isRead;
        this.relatedEntityId = relatedEntityId;
        this.relatedEntityType = relatedEntityType;
        this.CreateAt = LocalDateTime.now();
        this.UpdateAt = null;
        this.readDate = null;
    }

    public static Notification create(AppUser user, String subject, String message, NotificationType notificationType, LocalDateTime sentDate, Boolean isEmailSent, Long relatedEntityId, String relatedEntityType) {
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
        if (isEmailSent == null) {
            isEmailSent = false;
        }
        return new Notification(user, subject, message, notificationType, sentDate, isEmailSent, false, relatedEntityId, relatedEntityType);
    }

    public void update(String subject, String message, NotificationType notificationType, Boolean isEmailSent, Boolean isRead, Long relatedEntityId, String relatedEntityType) {
        if (subject != null && !subject.trim().isEmpty()) {
            this.subject = subject;
        }
        if (message != null && !message.trim().isEmpty()) {
            this.message = message;
        }
        if (notificationType != null) {
            this.notificationType = notificationType;
        }
        if (isEmailSent != null) {
            this.isEmailSent = isEmailSent;
        }
        if (isRead != null) {
            this.isRead = isRead;
            if (isRead && this.readDate == null) {
                this.readDate = LocalDateTime.now();
            } else if (!isRead) {
                this.readDate = null;
            }
        }
        if (relatedEntityId != null) {
            this.relatedEntityId = relatedEntityId;
        }
        if (relatedEntityType != null) {
            this.relatedEntityType = relatedEntityType;
        }
        this.UpdateAt = LocalDateTime.now();
    }

    public void markAsRead() {
        this.isRead = true;
        this.readDate = LocalDateTime.now();
        this.UpdateAt = LocalDateTime.now();
    }
}