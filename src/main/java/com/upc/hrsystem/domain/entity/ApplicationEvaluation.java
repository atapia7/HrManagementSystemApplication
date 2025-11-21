package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.EvaluationRecommendation;
import com.upc.hrsystem.domain.enums.EvaluationType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "application_evaluations", indexes = {
    @Index(name = "idx_evaluation_application", columnList = "advertisementAppUserId"),
    @Index(name = "idx_evaluation_evaluator", columnList = "evaluatorId"),
    @Index(name = "idx_evaluation_date", columnList = "evaluationDate")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationEvaluation  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertisementAppUserId", nullable = false)
    private Application advertisementAppUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluatorId", nullable = false)
    private AppUser evaluator;

    // Ratings detallados (1-10)
    @Column
    private Integer technicalSkillsRating;

    @Column
    private Integer communicationRating;

    @Column
    private Integer culturalFitRating;

    @Column
    private Integer problemSolvingRating;

    @Column
    private Integer leadershipRating;

    /**
     * Rating general (puede ser promedio o asignado manualmente)
     */
    @Column
    private Integer overallRating;

    @Column(columnDefinition = "TEXT")
    private String strengths;

    @Column(columnDefinition = "TEXT")
    private String weaknesses;

    @Column(columnDefinition = "TEXT")
    private String comments;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private EvaluationRecommendation recommendation;

    @Column(nullable = false)
    private LocalDateTime evaluationDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EvaluationType evaluationType;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private ApplicationEvaluation(Application advertisementAppUser, AppUser evaluator,
                                  Integer technicalSkillsRating, Integer communicationRating,
                                  Integer culturalFitRating, Integer problemSolvingRating,
                                  Integer leadershipRating, Integer overallRating,
                                  String strengths, String weaknesses, String comments,
                                  EvaluationRecommendation recommendation,
                                  LocalDateTime evaluationDate, EvaluationType evaluationType) {
        this.Application = advertisementAppUser;
        this.evaluator = evaluator;
        this.technicalSkillsRating = technicalSkillsRating;
        this.communicationRating = communicationRating;
        this.culturalFitRating = culturalFitRating;
        this.problemSolvingRating = problemSolvingRating;
        this.leadershipRating = leadershipRating;
        this.overallRating = overallRating;
        this.strengths = strengths;
        this.weaknesses = weaknesses;
        this.comments = comments;
        this.recommendation = recommendation;
        this.evaluationDate = evaluationDate;
        this.evaluationType = evaluationType;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }

    public static ApplicationEvaluation create(Application advertisementAppUser, AppUser evaluator,
                                               Integer technicalSkillsRating, Integer communicationRating,
                                               Integer culturalFitRating, Integer problemSolvingRating,
                                               Integer leadershipRating, Integer overallRating,
                                               String strengths, String weaknesses, String comments,
                                               EvaluationRecommendation recommendation,
                                               LocalDateTime evaluationDate, EvaluationType evaluationType) {
        if (Application == null) {
            throw new IllegalArgumentException("Application is required");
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
        validateRating(technicalSkillsRating, "Technical skills rating");
        validateRating(communicationRating, "Communication rating");
        validateRating(culturalFitRating, "Cultural fit rating");
        validateRating(problemSolvingRating, "Problem solving rating");
        validateRating(leadershipRating, "Leadership rating");
        validateRating(overallRating, "Overall rating");
        
        return new ApplicationEvaluation(advertisementAppUser, evaluator,
                technicalSkillsRating, communicationRating, culturalFitRating,
                problemSolvingRating, leadershipRating, overallRating,
                strengths, weaknesses, comments, recommendation,
                evaluationDate, evaluationType);
    }

    public void updateRatings(Integer technicalSkillsRating, Integer communicationRating,
                              Integer culturalFitRating, Integer problemSolvingRating,
                              Integer leadershipRating, Integer overallRating) {
        validateRating(technicalSkillsRating, "Technical skills rating");
        validateRating(communicationRating, "Communication rating");
        validateRating(culturalFitRating, "Cultural fit rating");
        validateRating(problemSolvingRating, "Problem solving rating");
        validateRating(leadershipRating, "Leadership rating");
        validateRating(overallRating, "Overall rating");
        
        if (technicalSkillsRating != null) this.technicalSkillsRating = technicalSkillsRating;
        if (communicationRating != null) this.communicationRating = communicationRating;
        if (culturalFitRating != null) this.culturalFitRating = culturalFitRating;
        if (problemSolvingRating != null) this.problemSolvingRating = problemSolvingRating;
        if (leadershipRating != null) this.leadershipRating = leadershipRating;
        if (overallRating != null) this.overallRating = overallRating;
        
        this.updatedAt = LocalDateTime.now();
    }

    public void updateFeedback(String strengths, String weaknesses, String comments,
                               EvaluationRecommendation recommendation) {
        if (strengths != null) this.strengths = strengths;
        if (weaknesses != null) this.weaknesses = weaknesses;
        if (comments != null) this.comments = comments;
        if (recommendation != null) this.recommendation = recommendation;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer calculateAverageRating() {
        int count = 0;
        int sum = 0;
        
        if (technicalSkillsRating != null) { sum += technicalSkillsRating; count++; }
        if (communicationRating != null) { sum += communicationRating; count++; }
        if (culturalFitRating != null) { sum += culturalFitRating; count++; }
        if (problemSolvingRating != null) { sum += problemSolvingRating; count++; }
        if (leadershipRating != null) { sum += leadershipRating; count++; }
        
        return count > 0 ? sum / count : null;
    }

    private static void validateRating(Integer rating, String fieldName) {
        if (rating != null && (rating < 1 || rating > 10)) {
            throw new IllegalArgumentException(fieldName + " must be between 1 and 10");
        }
    }
}