package com.upc.hrsystem.application.applicant.skill.Command;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import lombok.Value;

@Value
public class CreateApplicantSkillCommand {
    Long applicantId;
    Long skillId;
    ProficiencyLevel proficiencyLevel;
    Integer yearsOfExperience;
    boolean isVerified;
    String verificationMethod;
    String notes;
    boolean isFeatured;
}
