package com.upc.hrsystem.application.skill.Command;

import com.upc.hrsystem.domain.enums.SkillCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class CreateSkillCommand {
    String name;
    SkillCategory category;
    String description;
    Long relatedJobCategoryId;
}
