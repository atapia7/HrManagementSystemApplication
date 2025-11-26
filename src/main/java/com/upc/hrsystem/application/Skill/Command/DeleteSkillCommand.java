package com.upc.hrsystem.application.Skill.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteSkillCommand {
    Long skillId;
}
