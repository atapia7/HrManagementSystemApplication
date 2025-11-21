package com.upc.hrsystem.infrastructure.DTOs.skill;

import com.upc.hrsystem.domain.enums.SkillCategory;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSkillRequest {
    
    @Size(max = 100, message = "Skill name must not exceed 100 characters")
    private String name;
    
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;
    
    private SkillCategory category;
    
    private Boolean isActive;
}
