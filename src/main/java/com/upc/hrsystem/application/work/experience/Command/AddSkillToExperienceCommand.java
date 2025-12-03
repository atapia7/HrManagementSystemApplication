package com.upc.hrsystem.application.work.experience.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class AddSkillToExperienceCommand {
    Long workExperienceId;
    Long skillId;
}
