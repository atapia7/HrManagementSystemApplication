package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "JobPosting", indexes = {
    @Index(name = "idx_ad_status", columnList = "status"),
    @Index(name = "idx_ad_company", columnList = "company_id"),
    @Index(name = "idx_ad_posted_date", columnList = "postedDate"),
    @Index(name = "idx_ad_deadline", columnList = "applicationDeadline")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobPosting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String requirements;

    @Column(columnDefinition = "TEXT")
    private String responsibilities;

    @Column(columnDefinition = "TEXT")
    private String benefits;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private JobCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EmploymentType employmentType;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private ExperienceLevel experienceLevel;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private EducationLevel minimumEducation;

    @Column(precision = 10, scale = 2)
    private BigDecimal salaryMin;

    @Column(precision = 10, scale = 2)
    private BigDecimal salaryMax;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private SalaryPeriod salaryPeriod;

    @Column
    private Integer vacancies;

    @ManyToMany
    @JoinTable(
        name = "advertisement_required_skills",
        joinColumns = @JoinColumn(name = "advertisement_id"),
        inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    @Builder.Default
    private Set<Skill> requiredSkills = new HashSet<>();

    @Column(nullable = false)
    private LocalDate postedDate;

    @Column
    private LocalDate applicationDeadline;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private JobPostingStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id")
    private AppUser recruiter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hiring_team_id")
    private HiringTeam hiringTeam;

    @Column
    private Integer viewCount;

    @Column
    private Integer applicationCount;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime publishedAt;

    private LocalDateTime closedAt;

    @OneToMany(mappedBy = "advertisement", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AdvertisementAppUser> advertisementAppUsers = new ArrayList<>();

    private Advertisement(String title, String description, String requirements,
                         String responsibilities, String benefits, JobCategory category,
                         Location location, EmploymentType employmentType,
                         ExperienceLevel experienceLevel, EducationLevel minimumEducation,
                         BigDecimal salaryMin, BigDecimal salaryMax, SalaryPeriod salaryPeriod,
                         Integer vacancies, LocalDate applicationDeadline,
                         AppUser recruiter, Company company, HiringTeam hiringTeam) {
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.responsibilities = responsibilities;
        this.benefits = benefits;
        this.category = category;
        this.location = location;
        this.employmentType = employmentType;
        this.experienceLevel = experienceLevel;
        this.minimumEducation = minimumEducation;
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
        this.salaryPeriod = salaryPeriod;
        this.vacancies = vacancies != null ? vacancies : 1;
        this.applicationDeadline = applicationDeadline;
        this.recruiter = recruiter;
        this.company = company;
        this.hiringTeam = hiringTeam;
        this.status = JobPostingStatus.DRAFT;
        this.postedDate = LocalDate.now();
        this.viewCount = 0;
        this.applicationCount = 0;
        this.requiredSkills = new HashSet<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
        this.advertisementAppUsers = new ArrayList<>();
    }

    public static Advertisement create(String title, String description, String requirements,
                                      String responsibilities, String benefits,
                                      JobCategory category, Location location,
                                      EmploymentType employmentType, ExperienceLevel experienceLevel,
                                      EducationLevel minimumEducation, BigDecimal salaryMin,
                                      BigDecimal salaryMax, SalaryPeriod salaryPeriod,
                                      Integer vacancies, LocalDate applicationDeadline,
                                      AppUser recruiter, Company company, HiringTeam hiringTeam) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description is required");
        }
        if (location == null) {
            throw new IllegalArgumentException("Location is required");
        }
        if (employmentType == null) {
            throw new IllegalArgumentException("Employment type is required");
        }
        if (company == null) {
            throw new IllegalArgumentException("Company is required");
        }
        if (salaryMin != null && salaryMax != null && salaryMin.compareTo(salaryMax) > 0) {
            throw new IllegalArgumentException("Salary min cannot be greater than salary max");
        }
        return new Advertisement(title, description, requirements, responsibilities, benefits,
                               category, location, employmentType, experienceLevel, minimumEducation,
                               salaryMin, salaryMax, salaryPeriod, vacancies, applicationDeadline,
                               recruiter, company, hiringTeam);
    }

    public void update(String title, String description, String requirements,
                      String responsibilities, String benefits, JobCategory category,
                      Location location, EmploymentType employmentType,
                      ExperienceLevel experienceLevel, EducationLevel minimumEducation,
                      BigDecimal salaryMin, BigDecimal salaryMax, SalaryPeriod salaryPeriod,
                      Integer vacancies, LocalDate applicationDeadline) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
        if (description != null && !description.trim().isEmpty()) {
            this.description = description;
        }
        if (requirements != null) {
            this.requirements = requirements;
        }
        if (responsibilities != null) {
            this.responsibilities = responsibilities;
        }
        if (benefits != null) {
            this.benefits = benefits;
        }
        if (category != null) {
            this.category = category;
        }
        if (location != null) {
            this.location = location;
        }
        if (employmentType != null) {
            this.employmentType = employmentType;
        }
        if (experienceLevel != null) {
            this.experienceLevel = experienceLevel;
        }
        if (minimumEducation != null) {
            this.minimumEducation = minimumEducation;
        }
        if (salaryMin != null) {
            this.salaryMin = salaryMin;
        }
        if (salaryMax != null) {
            this.salaryMax = salaryMax;
        }
        if (salaryPeriod != null) {
            this.salaryPeriod = salaryPeriod;
        }
        if (vacancies != null) {
            this.vacancies = vacancies;
        }
        if (applicationDeadline != null) {
            this.applicationDeadline = applicationDeadline;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void addRequiredSkill(Skill skill) {
        if (skill == null) {
            throw new IllegalArgumentException("Skill cannot be null");
        }
        this.requiredSkills.add(skill);
        this.updatedAt = LocalDateTime.now();
    }

    public void removeRequiredSkill(Skill skill) {
        if (skill == null) {
            throw new IllegalArgumentException("Skill cannot be null");
        }
        this.requiredSkills.remove(skill);
        this.updatedAt = LocalDateTime.now();
    }

    public void publish() {
        if (this.status != JobPostingStatus.DRAFT) {
            throw new IllegalStateException("Only draft job postings can be published");
        }
        this.status = JobPostingStatus.ACTIVE;
        this.publishedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void close() {
        if (this.status == JobPostingStatus.CLOSED) {
            throw new IllegalStateException("Job posting is already closed");
        }
        this.status = JobPostingStatus.CLOSED;
        this.closedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void pause() {
        if (this.status != JobPostingStatus.ACTIVE) {
            throw new IllegalStateException("Only active job postings can be paused");
        }
        this.status = JobPostingStatus.PAUSED;
        this.updatedAt = LocalDateTime.now();
    }

    public void reactivate() {
        if (this.status != JobPostingStatus.PAUSED) {
            throw new IllegalStateException("Only paused job postings can be reactivated");
        }
        this.status = JobPostingStatus.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void incrementViewCount() {
        this.viewCount++;
        this.updatedAt = LocalDateTime.now();
    }

    public void incrementApplicationCount() {
        this.applicationCount++;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isActive() {
        return this.status == JobPostingStatus.ACTIVE;
    }

    public boolean isExpired() {
        return this.applicationDeadline != null && 
               LocalDate.now().isAfter(this.applicationDeadline);
    }

    public boolean hasApplications() {
        return !advertisementAppUsers.isEmpty();
    }
}