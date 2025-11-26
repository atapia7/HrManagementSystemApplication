package com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateApplicantSkillRequest {
    
    @NotNull(message = "Applicant ID is required")
    private Long applicantId;
    
    @NotNull(message = "Skill ID is required")
    private Long skillId;
    
    @NotNull(message = "Proficiency level is required")
    private ProficiencyLevel proficiencyLevel;
    
    @NotNull(message = "Years of experience is required")
    @Min(value = 0, message = "Years of experience must be >= 0")
    @Max(value = 50, message = "Years of experience must be <= 50")
    private Integer yearsOfExperience;
    
    private boolean isVerified;
    
    @Size(max = 200, message = "Verification method must not exceed 200 characters")
    private String verificationMethod;
    
    @Size(max = 5000, message = "Notes must not exceed 5000 characters")
    private String notes;
    
    private boolean isFeatured;
}
