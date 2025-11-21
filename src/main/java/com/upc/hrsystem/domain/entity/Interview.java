package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.InterviewStatus;
import com.upc.hrsystem.domain.enums.InterviewType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "interviews", indexes = {
    @Index(name = "idx_interview_application", columnList = "advertisementAppUserId"),
    @Index(name = "idx_interview_interviewer", columnList = "interviewerId"),
    @Index(name = "idx_interview_date", columnList = "scheduledDate"),
    @Index(name = "idx_interview_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Interview  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisementAppUserId", nullable = false)
    private Application advertisementAppUser;

    @Column(nullable = false)
    private LocalDateTime scheduledDate;

    @Column
    private Integer durationMinutes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interviewerId", nullable = false)
    private AppUser interviewer;

    @Column(length = 200)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private InterviewType interviewType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private InterviewStatus status;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(columnDefinition = "TEXT")
    private String feedback;

    /**
     * Rating del candidato dado por el entrevistador (1-10)
     */
    @Column
    private Integer rating;

    private LocalDateTime completedDate;

    @Column(nullable = false)
    private boolean reminderSentToCandidate;

    @Column(nullable = false)
    private boolean reminderSentToInterviewer;

    private LocalDateTime reminderSentToCandidateAt;

    private LocalDateTime reminderSentToInterviewerAt;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Interview(Application advertisementAppUser, LocalDateTime scheduledDate,
                     Integer durationMinutes, AppUser interviewer, String location,
                     InterviewType interviewType, String notes) {
        this.Application = advertisementAppUser;
        this.scheduledDate = scheduledDate;
        this.durationMinutes = durationMinutes;
        this.interviewer = interviewer;
        this.location = location;
        this.interviewType = interviewType;
        this.notes = notes;
        this.status = InterviewStatus.SCHEDULED;
        this.reminderSentToCandidate = false;
        this.reminderSentToInterviewer = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }

    public static Interview create(Application advertisementAppUser, LocalDateTime scheduledDate,
                                   Integer durationMinutes, AppUser interviewer, String location,
                                   InterviewType interviewType, String notes) {
        if (Application == null) {
            throw new IllegalArgumentException("Application is required");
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
        if (durationMinutes != null && durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0");
        }
        return new Interview(advertisementAppUser, scheduledDate, durationMinutes, interviewer,
                           location, interviewType, notes);
    }

    public void reschedule(LocalDateTime newScheduledDate, Integer newDuration) {
        if (this.status == InterviewStatus.COMPLETED || this.status == InterviewStatus.CANCELLED) {
            throw new IllegalStateException("Cannot reschedule a completed or cancelled interview");
        }
        if (newScheduledDate == null) {
            throw new IllegalArgumentException("New scheduled date is required");
        }
        if (newDuration != null && newDuration <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0");
        }
        this.scheduledDate = newScheduledDate;
        if (newDuration != null) {
            this.durationMinutes = newDuration;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void complete(String feedback, Integer rating) {
        if (this.status == InterviewStatus.COMPLETED) {
            throw new IllegalStateException("Interview is already completed");
        }
        if (this.status == InterviewStatus.CANCELLED) {
            throw new IllegalStateException("Cannot complete a cancelled interview");
        }
        if (rating != null && (rating < 1 || rating > 10)) {
            throw new IllegalArgumentException("Rating must be between 1 and 10");
        }
        this.status = InterviewStatus.COMPLETED;
        this.feedback = feedback;
        this.rating = rating;
        this.completedDate = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status == InterviewStatus.COMPLETED) {
            throw new IllegalStateException("Cannot cancel a completed interview");
        }
        if (this.status == InterviewStatus.CANCELLED) {
            throw new IllegalStateException("Interview is already cancelled");
        }
        this.status = InterviewStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    public void markNoShow() {
        if (this.status == InterviewStatus.COMPLETED) {
            throw new IllegalStateException("Cannot mark completed interview as no-show");
        }
        this.status = InterviewStatus.NO_SHOW;
        this.completedDate = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void sendReminderToCandidate() {
        this.reminderSentToCandidate = true;
        this.reminderSentToCandidateAt = LocalDateTime.now();
    }

    public void sendReminderToInterviewer() {
        this.reminderSentToInterviewer = true;
        this.reminderSentToInterviewerAt = LocalDateTime.now();
    }

    public void updateNotes(String notes) {
        this.notes = notes;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateLocation(String location) {
        if (this.status == InterviewStatus.COMPLETED || this.status == InterviewStatus.CANCELLED) {
            throw new IllegalStateException("Cannot update location of completed or cancelled interview");
        }
        this.location = location;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isCompleted() {
        return this.status == InterviewStatus.COMPLETED;
    }

    public boolean isPending() {
        return this.status == InterviewStatus.SCHEDULED || this.status == InterviewStatus.IN_PROGRESS;
    }
}
