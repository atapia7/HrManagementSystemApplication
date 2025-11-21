package com.upc.hrsystem.application.Skill.Query;

import com.upc.hrsystem.domain.enums.SkillCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListSkillsQuery {
    private SkillCategory category;
    private Boolean isActive;
}
