package com.upc.hrsystem.infrastructure.DTOs.Application;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.enums.ApplicationSource;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class ApplicationResponse {
    Long id;
    Long jobPostingId;
    String jobPostingTitle;
    Long appUserId;
    String appUserName;
    ApplicationStatus status;
    ApplicationSource source;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime appliedDate;
    String coverLetter;
    String cvPath;
    Integer matchingScore;
    Integer yearsOfExperience;
    String notes;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime reviewedDate;
    Long reviewedById;
    String reviewedByName;
    Long currentStageId;
    String currentStageName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime stageChangedAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;

    public static ApplicationResponse from(Application application) {
        return ApplicationResponse.builder()
                .id(application.getId())
                .jobPostingId(application.getJobPosting().getId())
                .jobPostingTitle(application.getJobPosting().getTitle())
                .appUserId(application.getAppUser().getId())
                .appUserName(application.getAppUser().getFirstName() + " " + application.getAppUser().getLastName())
                .status(application.getStatus())
                .source(application.getSource())
                .appliedDate(application.getAppliedDate())
                .coverLetter(application.getCoverLetter())
                .cvPath(application.getCvPath())
                .matchingScore(application.getMatchingScore())
                .yearsOfExperience(application.getYearsOfExperience())
                .notes(application.getNotes())
                .reviewedDate(application.getReviewedDate())
                .reviewedById(application.getReviewedBy() != null ? application.getReviewedBy().getId() : null)
                .reviewedByName(application.getReviewedBy() != null ? 
                    application.getReviewedBy().getFirstName() + " " + application.getReviewedBy().getLastName() : null)
                .currentStageId(application.getCurrentStage() != null ? application.getCurrentStage().getId() : null)
                .currentStageName(application.getCurrentStage() != null ? application.getCurrentStage().getName() : null)
                .stageChangedAt(application.getStageChangedAt())
                .createdAt(application.getCreatedAt())
                .updatedAt(application.getUpdatedAt())
                .build();
    }
}
