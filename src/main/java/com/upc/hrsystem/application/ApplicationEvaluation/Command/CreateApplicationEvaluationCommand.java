package com.upc.hrsystem.application.ApplicationEvaluation.Command;

import com.upc.hrsystem.domain.enums.EvaluationType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CreateApplicationEvaluationCommand {
    Long advertisementAppUserId;
    Long evaluatorId;
    Integer rating;
    String comments;
    LocalDateTime evaluationDate;
    EvaluationType evaluationType;
}

