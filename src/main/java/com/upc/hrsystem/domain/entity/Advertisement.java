package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.JobType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "advertisements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Advertisement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime CreateAt;

    @Column(nullable = true)
    private LocalDateTime UpdateAt;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false)
    private Boolean status;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id") // Le decimos qué columna usar
    private JobCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location; // Este campo es todo lo que necesitas

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private JobType jobType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id")
    private AppUser recruiter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @OneToMany(mappedBy = "advertisement", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AdvertisementAppUser> advertisementAppUsers = new ArrayList<>();

    private Advertisement(String title, Boolean status, String description, JobCategory category, Location location, JobType jobType, AppUser recruiter, Company company) {
        this.title = title;
        this.status = status;
        this.description = description;
        this.category = category;
        this.location = location;
        this.jobType = jobType;
        this.recruiter = recruiter;
        this.company = company;
        this.CreateAt = LocalDateTime.now();
        this.UpdateAt = null;
        this.advertisementAppUsers = new ArrayList<>();
    }

    public static Advertisement create(String title, Boolean status, String description, JobCategory category, Location location, JobType jobType, AppUser recruiter, Company company) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description is required");
        }
        if (location == null) {
            throw new IllegalArgumentException("Location is required");
        }
        if (jobType == null) {
            throw new IllegalArgumentException("JobType is required");
        }
        if (company == null) {
            throw new IllegalArgumentException("Company is required");
        }
        if (status == null) {
            status = true;
        }
        return new Advertisement(title, status, description, category, location, jobType, recruiter, company);
    }

    public void update(String title, Boolean status, String description, JobCategory category, Location location, JobType jobType, AppUser recruiter, Company company) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
        if (status != null) {
            this.status = status;
        }
        if (description != null && !description.trim().isEmpty()) {
            this.description = description;
        }
        if (category != null) {
            this.category = category;
        }
        if (location != null) {
            this.location = location;
        }
        if (jobType != null) {
            this.jobType = jobType;
        }
        if (recruiter != null) {
            this.recruiter = recruiter;
        }
        if (company != null) {
            this.company = company;
        }
        this.UpdateAt = LocalDateTime.now();
    }

    public boolean hasApplications() {
        return !advertisementAppUsers.isEmpty();
    }
}