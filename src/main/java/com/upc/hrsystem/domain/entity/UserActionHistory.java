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

    @Column(nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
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
}