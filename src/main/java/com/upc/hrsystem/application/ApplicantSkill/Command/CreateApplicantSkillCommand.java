package com.upc.hrsystem.application.ApplicantSkill.Command;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateApplicantSkillCommand {
    private Long appUserId;
    private Long skillId;
    private ProficiencyLevel proficiencyLevel;
    private Integer yearsOfExperience;
    private String notes;
}
