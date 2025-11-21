package com.upc.hrsystem.infrastructure.DTOs.ApplicationEvaluation;

import com.upc.hrsystem.domain.enums.EvaluationType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateApplicationEvaluationRequest {

    @Min(value = 1, message = "La calificación debe ser al menos 1")
    @Max(value = 10, message = "La calificación no puede exceder 10")
    private Integer rating;

    private String comments;

    private LocalDateTime evaluationDate;

    private EvaluationType evaluationType;
}

