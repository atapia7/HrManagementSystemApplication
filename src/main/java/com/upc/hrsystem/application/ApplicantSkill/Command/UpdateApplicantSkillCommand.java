package com.upc.hrsystem.application.ApplicantSkill.Command;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import lombok.Value;

@Value
public class UpdateApplicantSkillCommand {
    Long id;
    ProficiencyLevel proficiencyLevel;
    Integer yearsOfExperience;
    String notes;
}
