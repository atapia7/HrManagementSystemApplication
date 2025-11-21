package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.EvaluationType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "application_evaluations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationEvaluation  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisementAppUserId", nullable = false)
    private AdvertisementAppUser advertisementAppUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluatorId", nullable = false)
    private AppUser evaluator;

    @Column
    private Integer rating; // Calificación numérica (ej: 1-10)

    @Column(columnDefinition = "TEXT")
    private String comments;

    @Column(nullable = false)
    private LocalDateTime evaluationDate;

    // Cambiado a Enum
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EvaluationType evaluationType;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

    private ApplicationEvaluation(AdvertisementAppUser advertisementAppUser, AppUser evaluator, Integer rating, String comments, LocalDateTime evaluationDate, EvaluationType evaluationType) {
        this.advertisementAppUser = advertisementAppUser;
        this.evaluator = evaluator;
        this.rating = rating;
        this.comments = comments;
        this.evaluationDate = evaluationDate;
        this.evaluationType = evaluationType;
        this.CreateAt = LocalDateTime.now();
        this.UpdateAt = null;
    }

    public static ApplicationEvaluation create(AdvertisementAppUser advertisementAppUser, AppUser evaluator, Integer rating, String comments, LocalDateTime evaluationDate, EvaluationType evaluationType) {
        if (advertisementAppUser == null) {
            throw new IllegalArgumentException("AdvertisementAppUser is required");
        }
        if (evaluator == null) {
            throw new IllegalArgumentException("Evaluator is required");
        }
        if (evaluationDate == null) {
            throw new IllegalArgumentException("Evaluation date is required");
        }
        if (evaluationType == null) {
            throw new IllegalArgumentException("EvaluationType is required");
        }
        if (rating != null && (rating < 1 || rating > 10)) {
            throw new IllegalArgumentException("Rating must be between 1 and 10");
        }
        return new ApplicationEvaluation(advertisementAppUser, evaluator, rating, comments, evaluationDate, evaluationType);
    }

    public void update(Integer rating, String comments, LocalDateTime evaluationDate, EvaluationType evaluationType) {
        if (rating != null) {
            if (rating < 1 || rating > 10) {
                throw new IllegalArgumentException("Rating must be between 1 and 10");
            }
            this.rating = rating;
        }
        if (comments != null) {
            this.comments = comments;
        }
        if (evaluationDate != null) {
            this.evaluationDate = evaluationDate;
        }
        if (evaluationType != null) {
            this.evaluationType = evaluationType;
        }
        this.UpdateAt = LocalDateTime.now();
    }
}