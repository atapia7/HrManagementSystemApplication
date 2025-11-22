package com.upc.hrsystem.infrastructure.DTOs.JobPosting;

import com.upc.hrsystem.domain.enums.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateJobPostingRequest {
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 5000, message = "Description must not exceed 5000 characters")
    private String description;

    @Size(max = 3000, message = "Requirements must not exceed 3000 characters")
    private String requirements;

    @Size(max = 3000, message = "Responsibilities must not exceed 3000 characters")
    private String responsibilities;

    @Size(max = 2000, message = "Benefits must not exceed 2000 characters")
    private String benefits;

    private Long categoryId;

    @NotNull(message = "Location ID is required")
    private Long locationId;

    @NotNull(message = "Employment type is required")
    private EmploymentType employmentType;

    private ExperienceLevel experienceLevel;
    private EducationLevel minimumEducation;

    @DecimalMin(value = "0.0", message = "Salary min must be non-negative")
    private BigDecimal salaryMin;

    @DecimalMin(value = "0.0", message = "Salary max must be non-negative")
    private BigDecimal salaryMax;

    private SalaryPeriod salaryPeriod;

    @Min(value = 1, message = "Vacancies must be at least 1")
    private Integer vacancies;

    @Future(message = "Application deadline must be in the future")
    private LocalDate applicationDeadline;

    private Long recruiterId;

    @NotNull(message = "Company ID is required")
    private Long companyId;

    private Long hiringTeamId;
}
