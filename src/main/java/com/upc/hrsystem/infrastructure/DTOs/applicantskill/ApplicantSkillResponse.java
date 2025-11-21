package com.upc.hrsystem.infrastructure.DTOs.applicantskill;

import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantSkillResponse {
    private Long id;
    private Long appUserId;
    private String appUserName;
    private Long skillId;
    private String skillName;
    private ProficiencyLevel proficiencyLevel;
    private Integer yearsOfExperience;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
