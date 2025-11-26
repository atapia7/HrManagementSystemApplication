package com.upc.hrsystem.application.ApplicantSkill.Command;

import lombok.Value;

@Value
public class VerifySkillCommand {
    Long id;
    String verificationMethod;
}
