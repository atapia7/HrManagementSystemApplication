package com.upc.hrsystem.application.Skill.Command;

import com.upc.hrsystem.domain.enums.SkillCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSkillCommand {
    private Long id;
    private String name;
    private String description;
    private SkillCategory category;
    private Boolean isActive;
}
