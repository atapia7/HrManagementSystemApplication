package com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateApplicantSkillRequest {
    
    private ProficiencyLevel proficiencyLevel;
    
    @Min(value = 0, message = "Years of experience must be >= 0")
    @Max(value = 50, message = "Years of experience must be <= 50")
    private Integer yearsOfExperience;
    
    @Size(max = 5000, message = "Notes must not exceed 5000 characters")
    private String notes;
}
