package com.upc.hrsystem.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "work_experiences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkExperience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appUserId", nullable = false)
    private AppUser appUser;

    @Column(nullable = false, length = 200)
    private String companyName;

    @Column(nullable = false, length = 200)
    private String position; // Cargo o puesto

    @Column(nullable = false)
    private LocalDate startDate;

    @Column
    private LocalDate endDate;

    @Column(nullable = false)
    private Boolean isCurrentJob; // Si es el trabajo actual

    @Column(columnDefinition = "TEXT")
    private String description; // Responsabilidades y logros

    @Column(length = 100)
    private String location; // Ubicación del trabajo

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    private WorkExperience(AppUser appUser, String companyName, String position, LocalDate startDate, LocalDate endDate, Boolean isCurrentJob, String description, String location) {
        this.appUser = appUser;
        this.companyName = companyName;
        this.position = position;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isCurrentJob = isCurrentJob;
        this.description = description;
        this.location = location;
        this.createAt = LocalDateTime.now();
        this.updateAt = null;
    }

    public static WorkExperience create(AppUser appUser, String companyName, String position, LocalDate startDate, LocalDate endDate, Boolean isCurrentJob, String description, String location) {
        if (appUser == null) {
            throw new IllegalArgumentException("AppUser is required");
        }
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position is required");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("Start date is required");
        }
        if (isCurrentJob == null) {
            isCurrentJob = false;
        }
        if (isCurrentJob && endDate != null) {
            throw new IllegalArgumentException("End date cannot be set for current job");
        }
        if (!isCurrentJob && endDate == null) {
            throw new IllegalArgumentException("End date is required for past jobs");
        }
        return new WorkExperience(appUser, companyName, position, startDate, endDate, isCurrentJob, description, location);
    }

    public void update(String companyName, String position, LocalDate startDate, LocalDate endDate, Boolean isCurrentJob, String description, String location) {
        if (companyName != null && !companyName.trim().isEmpty()) {
            this.companyName = companyName;
        }
        if (position != null && !position.trim().isEmpty()) {
            this.position = position;
        }
        if (startDate != null) {
            this.startDate = startDate;
        }
        if (endDate != null) {
            this.endDate = endDate;
        }
        if (isCurrentJob != null) {
            this.isCurrentJob = isCurrentJob;
        }
        if (description != null) {
            this.description = description;
        }
        if (location != null) {
            this.location = location;
        }
        this.updateAt = LocalDateTime.now();
    }
}
