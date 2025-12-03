package com.upc.hrsystem.application.applicant.skill.Command;

import lombok.Value;

@Value
public class VerifySkillCommand {
    Long id;
    String verificationMethod;
}
