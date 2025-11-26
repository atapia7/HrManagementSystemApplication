package com.upc.hrsystem.infrastructure.DTOs.AcademicInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.enums.EducationLevel;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Value
@Builder
public class AcademicInfoResponse {
    Long id;
    Long appUserId;
    String institutionName;
    String degree;
    String fieldOfStudy;
    EducationLevel educationLevel;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate startDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate endDate;
    boolean isCompleted;
    boolean isCurrentlyEnrolled;
    String description;
    String achievements;
    String grade;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;

    public static AcademicInfoResponse from(AcademicInfo academicInfo) {
        return AcademicInfoResponse.builder()
                .id(academicInfo.getId())
                .appUserId(academicInfo.getAppUser().getId())
                .institutionName(academicInfo.getInstitutionName())
                .degree(academicInfo.getDegree())
                .fieldOfStudy(academicInfo.getFieldOfStudy())
                .educationLevel(academicInfo.getEducationLevel())
                .startDate(academicInfo.getStartDate())
                .endDate(academicInfo.getEndDate())
                .isCompleted(academicInfo.isCompleted())
                .isCurrentlyEnrolled(academicInfo.isCurrentlyEnrolled())
                .description(academicInfo.getDescription())
                .achievements(academicInfo.getAchievements())
                .grade(academicInfo.getGrade())
                .createdAt(academicInfo.getCreatedAt())
                .updatedAt(academicInfo.getUpdatedAt())
                .build();
    }
}
