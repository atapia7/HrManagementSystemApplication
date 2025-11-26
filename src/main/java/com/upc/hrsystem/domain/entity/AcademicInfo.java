package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.EducationLevel;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "academic_infos", indexes = {
    @Index(name = "idx_academic_user", columnList = "app_user_id"),
    @Index(name = "idx_academic_level", columnList = "educationLevel")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcademicInfo  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_user_id", nullable = false)
    private AppUser appUser;

    @Column(nullable = false, length = 200)
    private String institutionName;

    @Column(nullable = false, length = 200)
    private String degree;

    @Column(length = 100)
    private String fieldOfStudy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EducationLevel educationLevel;

    @Column
    private LocalDate startDate;

    @Column
    private LocalDate endDate;

    @Column(nullable = false)
    private boolean isCompleted;

    @Column(nullable = false)
    private boolean isCurrentlyEnrolled;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String achievements;

    @Column(length = 50)
    private String grade;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private AcademicInfo(AppUser appUser, String institutionName, String degree,
                        String fieldOfStudy, EducationLevel educationLevel,
                        LocalDate startDate, LocalDate endDate, boolean isCompleted,
                        boolean isCurrentlyEnrolled, String description,
                        String achievements, String grade) {
        this.appUser = appUser;
        this.institutionName = institutionName;
        this.degree = degree;
        this.fieldOfStudy = fieldOfStudy;
        this.educationLevel = educationLevel;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isCompleted = isCompleted;
        this.isCurrentlyEnrolled = isCurrentlyEnrolled;
        this.description = description;
        this.achievements = achievements;
        this.grade = grade;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }

    public static AcademicInfo create(AppUser appUser, String institutionName, String degree,
                                     String fieldOfStudy, EducationLevel educationLevel,
                                     LocalDate startDate, LocalDate endDate,
                                     boolean isCurrentlyEnrolled, String description,
                                     String achievements, String grade) {
        if (appUser == null) {
            throw new IllegalArgumentException("AppUser is required");
        }
        if (institutionName == null || institutionName.trim().isEmpty()) {
            throw new IllegalArgumentException("Institution name is required");
        }
        if (degree == null || degree.trim().isEmpty()) {
            throw new IllegalArgumentException("Degree is required");
        }
        if (educationLevel == null) {
            throw new IllegalArgumentException("Education level is required");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("Start date is required");
        }
        if (endDate != null && startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        boolean isCompleted = endDate != null && !isCurrentlyEnrolled;
        return new AcademicInfo(appUser, institutionName, degree, fieldOfStudy, educationLevel,
                              startDate, endDate, isCompleted, isCurrentlyEnrolled,
                              description, achievements, grade);
    }

    public void update(String institutionName, String degree, String fieldOfStudy,
                      EducationLevel educationLevel, LocalDate startDate, LocalDate endDate,
                      boolean isCurrentlyEnrolled, String description,
                      String achievements, String grade) {
        if (institutionName != null && !institutionName.trim().isEmpty()) {
            this.institutionName = institutionName;
        }
        if (degree != null && !degree.trim().isEmpty()) {
            this.degree = degree;
        }
        if (fieldOfStudy != null) {
            this.fieldOfStudy = fieldOfStudy;
        }
        if (educationLevel != null) {
            this.educationLevel = educationLevel;
        }
        if (startDate != null) {
            if (this.endDate != null && startDate.isAfter(this.endDate)) {
                throw new IllegalArgumentException("Start date must be before end date");
            }
            this.startDate = startDate;
        }
        if (endDate != null) {
            if (this.startDate != null && endDate.isBefore(this.startDate)) {
                throw new IllegalArgumentException("End date must be after start date");
            }
            this.endDate = endDate;
        }
        this.isCurrentlyEnrolled = isCurrentlyEnrolled;
        this.isCompleted = this.endDate != null && !isCurrentlyEnrolled;
        
        if (description != null) {
            this.description = description;
        }
        if (achievements != null) {
            this.achievements = achievements;
        }
        if (grade != null) {
            this.grade = grade;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsCompleted() {
        if (this.endDate == null) {
            this.endDate = LocalDate.now();
        }
        this.isCompleted = true;
        this.isCurrentlyEnrolled = false;
        this.updatedAt = LocalDateTime.now();
    }
}