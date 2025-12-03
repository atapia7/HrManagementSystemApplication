package com.upc.hrsystem.application.skill.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class ActivateSkillCommand {
    Long skillId;
}
