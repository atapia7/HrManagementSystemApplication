package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.enums.EmploymentType;
import com.upc.hrsystem.domain.enums.IndustryType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Value
@Builder
public class WorkExperienceResponse {
    Long id;
    Long appUserId;
    String appUserName;
    String companyName;
    String position;
    EmploymentType employmentType;
    IndustryType industryType;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate startDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate endDate;
    boolean isCurrentJob;
    String responsibilities;
    String achievements;
    String location;
    List<SkillInfo> skillsUsed;
    Integer durationInMonths;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;

    @Value
    @Builder
    public static class SkillInfo {
        Long id;
        String name;
    }

    public static WorkExperienceResponse from(WorkExperience experience) {
        return WorkExperienceResponse.builder()
                .id(experience.getId())
                .appUserId(experience.getAppUser().getId())
                .appUserName(experience.getAppUser().getFirstName() + " " + experience.getAppUser().getLastName())
                .companyName(experience.getCompanyName())
                .position(experience.getPosition())
                .employmentType(experience.getEmploymentType())
                .industryType(experience.getIndustryType())
                .startDate(experience.getStartDate())
                .endDate(experience.getEndDate())
                .isCurrentJob(experience.isCurrentJob())
                .responsibilities(experience.getResponsibilities())
                .achievements(experience.getAchievements())
                .location(experience.getLocation())
                .skillsUsed(experience.getSkillsUsed().stream()
                        .map(skill -> SkillInfo.builder()
                                .id(skill.getId())
                                .name(skill.getName())
                                .build())
                        .collect(Collectors.toList()))
                .durationInMonths(experience.calculateDurationInMonths())
                .createdAt(experience.getCreatedAt())
                .updatedAt(experience.getUpdatedAt())
                .build();
    }
}
