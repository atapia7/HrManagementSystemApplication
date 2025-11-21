package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.EmploymentType;
import com.upc.hrsystem.domain.enums.IndustryType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "work_experiences", indexes = {
    @Index(name = "idx_work_exp_user", columnList = "appUserId"),
    @Index(name = "idx_work_exp_company", columnList = "companyName")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkExperience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appUserId", nullable = false)
    private AppUser appUser;

    @Column(nullable = false, length = 200)
    private String companyName;

    @Column(nullable = false, length = 200)
    private String position;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EmploymentType employmentType;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private IndustryType industryType;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column
    private LocalDate endDate;

    @Column(nullable = false)
    private boolean isCurrentJob;

    @Column(columnDefinition = "TEXT")
    private String responsibilities;

    @Column(columnDefinition = "TEXT")
    private String achievements;

    @Column(length = 100)
    private String location;

    @ManyToMany
    @JoinTable(
        name = "work_experience_skills",
        joinColumns = @JoinColumn(name = "work_experience_id"),
        inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    @Builder.Default
    private Set<Skill> skillsUsed = new HashSet<>();

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private WorkExperience(AppUser appUser, String companyName, String position,
                          EmploymentType employmentType, IndustryType industryType,
                          LocalDate startDate, LocalDate endDate, boolean isCurrentJob,
                          String responsibilities, String achievements, String location) {
        this.appUser = appUser;
        this.companyName = companyName;
        this.position = position;
        this.employmentType = employmentType;
        this.industryType = industryType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isCurrentJob = isCurrentJob;
        this.responsibilities = responsibilities;
        this.achievements = achievements;
        this.location = location;
        this.skillsUsed = new HashSet<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }

    public static WorkExperience create(AppUser appUser, String companyName, String position,
                                       EmploymentType employmentType, IndustryType industryType,
                                       LocalDate startDate, LocalDate endDate, boolean isCurrentJob,
                                       String responsibilities, String achievements, String location) {
        if (appUser == null) {
            throw new IllegalArgumentException("AppUser is required");
        }
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position is required");
        }
        if (employmentType == null) {
            throw new IllegalArgumentException("Employment type is required");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("Start date is required");
        }
        if (isCurrentJob && endDate != null) {
            throw new IllegalArgumentException("End date cannot be set for current job");
        }
        if (!isCurrentJob && endDate == null) {
            throw new IllegalArgumentException("End date is required for past jobs");
        }
        if (endDate != null && startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("End date must be after start date");
        }
        return new WorkExperience(appUser, companyName, position, employmentType, industryType,
                                startDate, endDate, isCurrentJob, responsibilities, achievements, location);
    }

    public void update(String companyName, String position, EmploymentType employmentType,
                      IndustryType industryType, LocalDate startDate, LocalDate endDate,
                      boolean isCurrentJob, String responsibilities, String achievements, String location) {
        if (companyName != null && !companyName.trim().isEmpty()) {
            this.companyName = companyName;
        }
        if (position != null && !position.trim().isEmpty()) {
            this.position = position;
        }
        if (employmentType != null) {
            this.employmentType = employmentType;
        }
        if (industryType != null) {
            this.industryType = industryType;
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
        this.isCurrentJob = isCurrentJob;
        if (responsibilities != null) {
            this.responsibilities = responsibilities;
        }
        if (achievements != null) {
            this.achievements = achievements;
        }
        if (location != null) {
            this.location = location;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void addSkill(Skill skill) {
        if (skill == null) {
            throw new IllegalArgumentException("Skill cannot be null");
        }
        this.skillsUsed.add(skill);
        this.updatedAt = LocalDateTime.now();
    }

    public void removeSkill(Skill skill) {
        if (skill == null) {
            throw new IllegalArgumentException("Skill cannot be null");
        }
        this.skillsUsed.remove(skill);
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsEnded(LocalDate endDate) {
        if (this.isCurrentJob) {
            if (endDate == null) {
                endDate = LocalDate.now();
            }
            this.endDate = endDate;
            this.isCurrentJob = false;
            this.updatedAt = LocalDateTime.now();
        } else {
            throw new IllegalStateException("Work experience is already ended");
        }
    }

    public int calculateDurationInMonths() {
        LocalDate end = this.isCurrentJob ? LocalDate.now() : this.endDate;
        if (end == null || this.startDate == null) {
            return 0;
        }
        int years = end.getYear() - this.startDate.getYear();
        int months = end.getMonthValue() - this.startDate.getMonthValue();
        return years * 12 + months;
    }
}
