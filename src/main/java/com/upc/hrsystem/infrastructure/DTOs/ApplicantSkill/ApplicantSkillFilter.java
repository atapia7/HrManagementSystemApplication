package com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicantSkillFilter {
    private Long applicantId;
    private Long skillId;
    private ProficiencyLevel proficiencyLevel;
    private Boolean isVerified;
    private Boolean isFeatured;
    private Integer minYearsOfExperience;
}
