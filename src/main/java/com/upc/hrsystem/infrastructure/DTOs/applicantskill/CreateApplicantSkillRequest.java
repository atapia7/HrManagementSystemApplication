package com.upc.hrsystem.infrastructure.DTOs.applicantskill;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateApplicantSkillRequest {
    
    @NotNull(message = "User ID is required")
    private Long appUserId;
    
    @NotNull(message = "Skill ID is required")
    private Long skillId;
    
    @NotNull(message = "Proficiency level is required")
    private ProficiencyLevel proficiencyLevel;
    
    @Min(value = 0, message = "Years of experience must be non-negative")
    private Integer yearsOfExperience;
    
    private String notes;
}
