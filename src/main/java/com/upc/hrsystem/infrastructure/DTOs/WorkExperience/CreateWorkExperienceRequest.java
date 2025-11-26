package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import com.upc.hrsystem.domain.enums.EmploymentType;
import com.upc.hrsystem.domain.enums.IndustryType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateWorkExperienceRequest {
    @NotNull(message = "User ID is required")
    private Long appUserId;

    @NotBlank(message = "Company name is required")
    @Size(max = 200, message = "Company name must not exceed 200 characters")
    private String companyName;

    @NotBlank(message = "Position is required")
    @Size(max = 200, message = "Position must not exceed 200 characters")
    private String position;

    @NotNull(message = "Employment type is required")
    private EmploymentType employmentType;

    private IndustryType industryType;

    @NotNull(message = "Start date is required")
    @PastOrPresent(message = "Start date must be in the past or present")
    private LocalDate startDate;

    @PastOrPresent(message = "End date must be in the past or present")
    private LocalDate endDate;

    private Boolean isCurrentJob;

    @Size(max = 3000, message = "Responsibilities must not exceed 3000 characters")
    private String responsibilities;

    @Size(max = 2000, message = "Achievements must not exceed 2000 characters")
    private String achievements;

    @Size(max = 100, message = "Location must not exceed 100 characters")
    private String location;
}
