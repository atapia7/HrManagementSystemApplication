package com.upc.hrsystem.infrastructure.DTOs.JobPosting;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.JobPosting;
import com.upc.hrsystem.domain.enums.*;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Value
@Builder
public class JobPostingResponse {
    Long id;
    String title;
    String description;
    String requirements;
    String responsibilities;
    String benefits;
    Long categoryId;
    String categoryName;
    Long locationId;
    String locationName;
    EmploymentType employmentType;
    ExperienceLevel experienceLevel;
    EducationLevel minimumEducation;
    BigDecimal salaryMin;
    BigDecimal salaryMax;
    SalaryPeriod salaryPeriod;
    Integer vacancies;
    List<SkillInfo> requiredSkills;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate postedDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate applicationDeadline;
    JobPostingStatus status;
    Long recruiterId;
    String recruiterName;
    Long companyId;
    String companyName;
    Long hiringTeamId;
    String hiringTeamName;
    Integer viewCount;
    Integer applicationCount;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime publishedAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime closedAt;
    Boolean isActive;
    Boolean isExpired;
    Boolean hasApplications;

    @Value
    @Builder
    public static class SkillInfo {
        Long id;
        String name;
    }

    public static JobPostingResponse from(JobPosting jobPosting) {
        return JobPostingResponse.builder()
                .id(jobPosting.getId())
                .title(jobPosting.getTitle())
                .description(jobPosting.getDescription())
                .requirements(jobPosting.getRequirements())
                .responsibilities(jobPosting.getResponsibilities())
                .benefits(jobPosting.getBenefits())
                .categoryId(jobPosting.getCategory() != null ? jobPosting.getCategory().getId() : null)
                .categoryName(jobPosting.getCategory() != null ? jobPosting.getCategory().getName() : null)
                .locationId(jobPosting.getLocation().getId())
                .locationName(jobPosting.getLocation().getCity() + ", " + jobPosting.getLocation().getCountry())
                .employmentType(jobPosting.getEmploymentType())
                .experienceLevel(jobPosting.getExperienceLevel())
                .minimumEducation(jobPosting.getMinimumEducation())
                .salaryMin(jobPosting.getSalaryMin())
                .salaryMax(jobPosting.getSalaryMax())
                .salaryPeriod(jobPosting.getSalaryPeriod())
                .vacancies(jobPosting.getVacancies())
                .requiredSkills(jobPosting.getRequiredSkills().stream()
                        .map(skill -> SkillInfo.builder()
                                .id(skill.getId())
                                .name(skill.getName())
                                .build())
                        .collect(Collectors.toList()))
                .postedDate(jobPosting.getPostedDate())
                .applicationDeadline(jobPosting.getApplicationDeadline())
                .status(jobPosting.getStatus())
                .recruiterId(jobPosting.getRecruiter() != null ? jobPosting.getRecruiter().getId() : null)
                .recruiterName(jobPosting.getRecruiter() != null ?
                    jobPosting.getRecruiter().getFirstName() + " " + jobPosting.getRecruiter().getLastName() : null)
                .companyId(jobPosting.getCompany().getId())
                .companyName(jobPosting.getCompany().getName())
                .hiringTeamId(jobPosting.getHiringTeam() != null ? jobPosting.getHiringTeam().getId() : null)
                .hiringTeamName(jobPosting.getHiringTeam() != null ? jobPosting.getHiringTeam().getName() : null)
                .viewCount(jobPosting.getViewCount())
                .applicationCount(jobPosting.getApplicationCount())
                .createdAt(jobPosting.getCreatedAt())
                .updatedAt(jobPosting.getUpdatedAt())
                .publishedAt(jobPosting.getPublishedAt())
                .closedAt(jobPosting.getClosedAt())
                .isActive(jobPosting.isActive())
                .isExpired(jobPosting.isExpired())
                .hasApplications(jobPosting.hasApplications())
                .build();
    }
}
