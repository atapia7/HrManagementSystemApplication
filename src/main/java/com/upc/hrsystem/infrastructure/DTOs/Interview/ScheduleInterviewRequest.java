package com.upc.hrsystem.infrastructure.DTOs.Interview;

import com.upc.hrsystem.domain.enums.InterviewType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleInterviewRequest {

    @NotNull(message = "Application ID is required")
    private Long applicationId;

    @NotNull(message = "Interviewer ID is required")
    private Long interviewerId;

    @NotBlank(message = "Interview date is required")
    private String interviewDate;  // Ej: "2025-12-05" o "5 de Diciembre, 2025"

    @NotBlank(message = "Interview time is required")
    private String interviewTime;  // Ej: "10:00 AM"

    private Integer durationMinutes;  // Duración en minutos (opcional, default 60)

    private InterviewType interviewType;  // Tipo de entrevista (opcional, default VIRTUAL)

    private String notes;  // Notas adicionales (opcional)
}

