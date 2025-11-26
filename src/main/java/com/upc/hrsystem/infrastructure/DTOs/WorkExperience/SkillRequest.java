package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkillRequest {
    @NotNull(message = "Skill ID is required")
    private Long skillId;
}
