package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.UserActionType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_action_histories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserActionHistory  {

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

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private UserActionType actionType;

    @Column(nullable = false, length = 200)
    private String entityType;

    @Column
    private Long entityId;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String oldValues;

    @Column(columnDefinition = "TEXT")
    private String newValues;

    @Column(nullable = false)
    private LocalDateTime actionDate;

    @Column(length = 50)
    private String ipAddress;

    private UserActionHistory(AppUser user, UserActionType actionType, String entityType, Long entityId, String description, String oldValues, String newValues, LocalDateTime actionDate, String ipAddress) {
        this.user = user;
        this.actionType = actionType;
        this.entityType = entityType;
        this.entityId = entityId;
        this.description = description;
        this.oldValues = oldValues;
        this.newValues = newValues;
        this.actionDate = actionDate;
        this.ipAddress = ipAddress;
        this.CreateAt = LocalDateTime.now();
        this.UpdateAt = null;
    }

    public static UserActionHistory create(AppUser user, UserActionType actionType, String entityType, Long entityId, String description, String oldValues, String newValues, LocalDateTime actionDate, String ipAddress) {
        if (user == null) {
            throw new IllegalArgumentException("User is required");
        }
        if (actionType == null) {
            throw new IllegalArgumentException("ActionType is required");
        }
        if (entityType == null || entityType.trim().isEmpty()) {
            throw new IllegalArgumentException("EntityType is required");
        }
        if (actionDate == null) {
            actionDate = LocalDateTime.now();
        }
        return new UserActionHistory(user, actionType, entityType, entityId, description, oldValues, newValues, actionDate, ipAddress);
    }

    public void update(String description, String oldValues, String newValues, String ipAddress) {
        if (description != null) {
            this.description = description;
        }
        if (oldValues != null) {
            this.oldValues = oldValues;
        }
        if (newValues != null) {
            this.newValues = newValues;
        }
        if (ipAddress != null) {
            this.ipAddress = ipAddress;
        }
        this.UpdateAt = LocalDateTime.now();
    }
}