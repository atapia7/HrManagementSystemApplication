package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.InterviewType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "interviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Interview  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

    @Column(nullable = false)
    private Long advertisementAppUserId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisement_app_user_id", nullable = false)
    private AdvertisementAppUser advertisementAppUser;

    @Column(nullable = false)
    private LocalDateTime scheduledDate;

    @Column(nullable = false)
    private Long interviewerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interviewer_id", nullable = false)
    private AppUser interviewer;

    @Column(length = 200)
    private String location;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private InterviewType interviewType;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column
    private Boolean isCompleted;

    @Column
    private LocalDateTime completedDate;

    @Column(columnDefinition = "TEXT")
    private String feedback;

    @Column
    private Boolean notificationSent;
}
