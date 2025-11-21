package com.upc.hrsystem.infrastructure.DTOs.ApplicationEvaluation;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.ApplicationEvaluation;
import com.upc.hrsystem.domain.enums.EvaluationType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class ApplicationEvaluationResponse {
    Long id;
    Long advertisementAppUserId;
    Long advertisementId;
    Long appUserId;
    String appUserName;
    Long evaluatorId;
    String evaluatorName;
    Integer rating;
    String comments;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime evaluationDate;

    EvaluationType evaluationType;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;

    public static ApplicationEvaluationResponse from(ApplicationEvaluation evaluation) {
        return ApplicationEvaluationResponse.builder()
                .id(evaluation.getId())
                .advertisementAppUserId(evaluation.getAdvertisementAppUser() != null ? evaluation.getAdvertisementAppUser().getId() : null)
                .advertisementId(evaluation.getAdvertisementAppUser() != null && evaluation.getAdvertisementAppUser().getAdvertisement() != null ? 
                    evaluation.getAdvertisementAppUser().getAdvertisement().getId() : null)
                .appUserId(evaluation.getAdvertisementAppUser() != null && evaluation.getAdvertisementAppUser().getAppUser() != null ? 
                    evaluation.getAdvertisementAppUser().getAppUser().getId() : null)
                .appUserName(evaluation.getAdvertisementAppUser() != null && evaluation.getAdvertisementAppUser().getAppUser() != null ? 
                    evaluation.getAdvertisementAppUser().getAppUser().getFirstName() + " " + evaluation.getAdvertisementAppUser().getAppUser().getLastName() : null)
                .evaluatorId(evaluation.getEvaluator() != null ? evaluation.getEvaluator().getId() : null)
                .evaluatorName(evaluation.getEvaluator() != null ? 
                    evaluation.getEvaluator().getFirstName() + " " + evaluation.getEvaluator().getLastName() : null)
                .rating(evaluation.getRating())
                .comments(evaluation.getComments())
                .evaluationDate(evaluation.getEvaluationDate())
                .evaluationType(evaluation.getEvaluationType())
                .createAt(evaluation.getCreateAt())
                .updateAt(evaluation.getUpdateAt())
                .build();
    }
}

