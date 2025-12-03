package com.upc.hrsystem.web.dto.skill;

import com.upc.hrsystem.domain.enums.SkillCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkillFilter {
    String name;
    SkillCategory category;
    Boolean isActive;
    Long relatedJobCategoryId;
}
