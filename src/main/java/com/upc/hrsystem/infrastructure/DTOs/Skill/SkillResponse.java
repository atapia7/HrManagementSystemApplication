package com.upc.hrsystem.infrastructure.DTOs.Skill;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.enums.SkillCategory;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class SkillResponse {
    Long id;
    String name;
    SkillCategory category;
    String description;
    boolean isActive;
    Long relatedJobCategoryId;
    String relatedJobCategoryName;
    Integer candidateCount;
    Integer jobPostingCount;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;

    public static SkillResponse from(Skill skill) {
        return SkillResponse.builder()
                .id(skill.getId())
                .name(skill.getName())
                .category(skill.getCategory())
                .description(skill.getDescription())
                .isActive(skill.isActive())
                .relatedJobCategoryId(skill.getRelatedJobCategory() != null ? skill.getRelatedJobCategory().getId() : null)
                .relatedJobCategoryName(skill.getRelatedJobCategory() != null ? skill.getRelatedJobCategory().getName() : null)
                .candidateCount(skill.getCandidateCount())
                .jobPostingCount(skill.getJobPostingCount())
                .createdAt(skill.getCreatedAt())
                .updatedAt(skill.getUpdatedAt())
                .build();
    }
}
