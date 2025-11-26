package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.ApplicationSource;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "applications", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"job_posting_id", "app_user_id"}),
       indexes = {
           @Index(name = "idx_app_status", columnList = "status"),
           @Index(name = "idx_app_job_posting", columnList = "job_posting_id"),
           @Index(name = "idx_app_user", columnList = "app_user_id"),
           @Index(name = "idx_app_applied_date", columnList = "appliedDate")
       })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_posting_id", nullable = false)
    private JobPosting jobPosting;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private ApplicationStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private ApplicationSource source;

    @Column(nullable = false)
    private LocalDateTime appliedDate;

    @Column(columnDefinition = "TEXT")
    private String coverLetter;

    @Column(length = 500)
    private String cvPath;

    @Column
    private Integer matchingScore;

    @Column
    private Integer yearsOfExperience;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column
    private LocalDateTime reviewedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by_id")
    private AppUser reviewedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_stage_id")
    private RecruitmentStage currentStage;

    @Column
    private LocalDateTime stageChangedAt;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Interview> interviews = new ArrayList<>();

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ApplicationDocument> documents = new ArrayList<>();

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ApplicationEvaluation> evaluations = new ArrayList<>();

    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ApplicationStatusHistory> statusHistory = new ArrayList<>();

    private Application(JobPosting jobPosting, AppUser appUser,
                                 ApplicationSource source, String coverLetter,
                                 String cvPath, Integer yearsOfExperience) {
        this.jobPosting = jobPosting;
        this.appUser = appUser;
        this.source = source;
        this.coverLetter = coverLetter;
        this.cvPath = cvPath;
        this.yearsOfExperience = yearsOfExperience;
        this.status = ApplicationStatus.SUBMITTED;
        this.appliedDate = LocalDateTime.now();
        this.matchingScore = 0;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        this.interviews = new ArrayList<>();
        this.documents = new ArrayList<>();
        this.evaluations = new ArrayList<>();
        this.statusHistory = new ArrayList<>();
        
        // Add initial status history entry (fromStatus será null para la primera entrada)
        addStatusHistoryEntry(ApplicationStatus.SUBMITTED, "Application submitted");
    }

    public static Application create(JobPosting jobPosting, AppUser appUser,
                                             ApplicationSource source, String coverLetter,
                                             String cvPath, Integer yearsOfExperience) {
        if (jobPosting == null) {
            throw new IllegalArgumentException("JobPosting is required");
        }
        if (appUser == null) {
            throw new IllegalArgumentException("AppUser is required");
        }
        if (source == null) {
            throw new IllegalArgumentException("Application source is required");
        }
        if (yearsOfExperience != null && yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience must be non-negative");
        }
        return new Application(jobPosting, appUser, source, coverLetter,
                                       cvPath, yearsOfExperience);
    }

    public void updateStatus(ApplicationStatus newStatus, AppUser reviewedBy, String notes) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Status is required");
        }
        if (this.status == newStatus) {
            return; // No change
        }
        
        ApplicationStatus oldStatus = this.status;
        this.status = newStatus;
        this.reviewedBy = reviewedBy;
        this.reviewedDate = LocalDateTime.now();
        
        if (notes != null && !notes.trim().isEmpty()) {
            this.notes = notes;
        }
        
        this.updatedAt = LocalDateTime.now();
        
        // Add status history entry with old status
        addStatusHistoryEntryWithOldStatus(oldStatus, newStatus, notes);
    }

    private void addStatusHistoryEntry(ApplicationStatus toStatus, String notes) {
        // Para el estado inicial, fromStatus será null
        ApplicationStatusHistory history = ApplicationStatusHistory.createAutomated(
            this, null, toStatus, notes
        );
        this.statusHistory.add(history);
    }

    private void addStatusHistoryEntryWithOldStatus(ApplicationStatus fromStatus, ApplicationStatus toStatus, String notes) {
        ApplicationStatusHistory history = ApplicationStatusHistory.createAutomated(
            this, fromStatus, toStatus, notes
        );
        this.statusHistory.add(history);
    }

    public void updateMatchingScore(Integer score) {
        if (score != null && (score < 0 || score > 100)) {
            throw new IllegalArgumentException("Matching score must be between 0 and 100");
        }
        this.matchingScore = score;
        this.updatedAt = LocalDateTime.now();
    }

    public void moveToStage(RecruitmentStage stage) {
        if (stage == null) {
            throw new IllegalArgumentException("Stage cannot be null");
        }
        this.currentStage = stage;
        this.stageChangedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void addInterview(Interview interview) {
        if (interview == null) {
            throw new IllegalArgumentException("Interview cannot be null");
        }
        this.interviews.add(interview);
        this.updatedAt = LocalDateTime.now();
    }

    public void addDocument(ApplicationDocument document) {
        if (document == null) {
            throw new IllegalArgumentException("Document cannot be null");
        }
        this.documents.add(document);
        this.updatedAt = LocalDateTime.now();
    }

    public void addEvaluation(ApplicationEvaluation evaluation) {
        if (evaluation == null) {
            throw new IllegalArgumentException("Evaluation cannot be null");
        }
        this.evaluations.add(evaluation);
        this.updatedAt = LocalDateTime.now();
    }

    public void updateNotes(String notes) {
        this.notes = notes;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isActive() {
        return this.status == ApplicationStatus.SUBMITTED ||
               this.status == ApplicationStatus.SCREENING ||
               this.status == ApplicationStatus.SHORTLISTED ||
               this.status == ApplicationStatus.INTERVIEW ||
               this.status == ApplicationStatus.ASSESSMENT ||
               this.status == ApplicationStatus.OFFER;
    }

    public boolean isRejected() {
        return this.status == ApplicationStatus.REJECTED;
    }

    public boolean isHired() {
        return this.status == ApplicationStatus.HIRED;
    }

    public Integer getAverageEvaluationRating() {
        if (evaluations.isEmpty()) {
            return null;
        }
        
        int totalRating = 0;
        int count = 0;
        
        for (ApplicationEvaluation eval : evaluations) {
            if (eval.getOverallRating() != null) {
                totalRating += eval.getOverallRating();
                count++;
            }
        }
        
        return count > 0 ? totalRating / count : null;
    }
}
