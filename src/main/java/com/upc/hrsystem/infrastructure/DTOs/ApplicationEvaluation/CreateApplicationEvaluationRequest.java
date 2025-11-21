package com.upc.hrsystem.infrastructure.DTOs.ApplicationEvaluation;

import com.upc.hrsystem.domain.enums.EvaluationType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateApplicationEvaluationRequest {

    @NotNull(message = "La aplicación es requerida")
    private Long advertisementAppUserId;

    @NotNull(message = "El evaluador es requerido")
    private Long evaluatorId;

    @Min(value = 1, message = "La calificación debe ser al menos 1")
    @Max(value = 10, message = "La calificación no puede exceder 10")
    private Integer rating;

    private String comments;

    @NotNull(message = "La fecha de evaluación es requerida")
    private LocalDateTime evaluationDate;

    @NotNull(message = "El tipo de evaluación es requerido")
    private EvaluationType evaluationType;
}

