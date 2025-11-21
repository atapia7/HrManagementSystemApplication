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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisementAppUserId", nullable = false)
    private AdvertisementAppUser advertisementAppUser;

    @Column(nullable = false)
    private LocalDateTime scheduledDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interviewerId", nullable = false)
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

    private Interview(AdvertisementAppUser advertisementAppUser, LocalDateTime scheduledDate, AppUser interviewer, String location, InterviewType interviewType, String notes, Boolean isCompleted, LocalDateTime completedDate, String feedback, Boolean notificationSent) {
        this.advertisementAppUser = advertisementAppUser;
        this.scheduledDate = scheduledDate;
        this.interviewer = interviewer;
        this.location = location;
        this.interviewType = interviewType;
        this.notes = notes;
        this.isCompleted = isCompleted;
        this.completedDate = completedDate;
        this.feedback = feedback;
        this.notificationSent = notificationSent;
        this.CreateAt = LocalDateTime.now();
        this.UpdateAt = null;
    }

    public static Interview create(AdvertisementAppUser advertisementAppUser, LocalDateTime scheduledDate, AppUser interviewer, String location, InterviewType interviewType, String notes) {
        if (advertisementAppUser == null) {
            throw new IllegalArgumentException("AdvertisementAppUser is required");
        }
        if (scheduledDate == null) {
            throw new IllegalArgumentException("Scheduled date is required");
        }
        if (interviewer == null) {
            throw new IllegalArgumentException("Interviewer is required");
        }
        if (interviewType == null) {
            throw new IllegalArgumentException("InterviewType is required");
        }
        return new Interview(advertisementAppUser, scheduledDate, interviewer, location, interviewType, notes, false, null, null, false);
    }

    public void update(LocalDateTime scheduledDate, String location, InterviewType interviewType, String notes, Boolean isCompleted, LocalDateTime completedDate, String feedback, Boolean notificationSent) {
        if (scheduledDate != null) {
            this.scheduledDate = scheduledDate;
        }
        if (location != null) {
            this.location = location;
        }
        if (interviewType != null) {
            this.interviewType = interviewType;
        }
        if (notes != null) {
            this.notes = notes;
        }
        if (isCompleted != null) {
            this.isCompleted = isCompleted;
            if (isCompleted && completedDate == null) {
                this.completedDate = LocalDateTime.now();
            } else if (completedDate != null) {
                this.completedDate = completedDate;
            }
        }
        if (feedback != null) {
            this.feedback = feedback;
        }
        if (notificationSent != null) {
            this.notificationSent = notificationSent;
        }
        this.UpdateAt = LocalDateTime.now();
    }
}
