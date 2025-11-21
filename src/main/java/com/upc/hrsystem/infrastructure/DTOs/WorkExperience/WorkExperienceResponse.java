package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.WorkExperience;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Value
@Builder
public class WorkExperienceResponse {
    Long id;
    Long appUserId;
    String appUserName;
    String companyName;
    String position;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate startDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate endDate;

    Boolean isCurrentJob;
    String description;
    String location;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;

    public static WorkExperienceResponse from(WorkExperience workExperience) {
        return WorkExperienceResponse.builder()
                .id(workExperience.getId())
                .appUserId(workExperience.getAppUser() != null ? workExperience.getAppUser().getId() : null)
                .appUserName(workExperience.getAppUser() != null ? 
                    workExperience.getAppUser().getFirstName() + " " + workExperience.getAppUser().getLastName() : null)
                .companyName(workExperience.getCompanyName())
                .position(workExperience.getPosition())
                .startDate(workExperience.getStartDate())
                .endDate(workExperience.getEndDate())
                .isCurrentJob(workExperience.getIsCurrentJob())
                .description(workExperience.getDescription())
                .location(workExperience.getLocation())
                .createAt(workExperience.getCreateAt())
                .updateAt(workExperience.getUpdateAt())
                .build();
    }
}

