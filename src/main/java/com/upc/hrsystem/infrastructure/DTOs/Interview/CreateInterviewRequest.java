package com.upc.hrsystem.infrastructure.DTOs.Interview;

import com.upc.hrsystem.domain.enums.InterviewType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateInterviewRequest {

    @NotNull(message = "La aplicación es requerida")
    private Long advertisementAppUserId;

    @NotNull(message = "La fecha programada es requerida")
    private LocalDateTime scheduledDate;

    @NotNull(message = "El entrevistador es requerido")
    private Long interviewerId;

    @Size(max = 200, message = "La ubicación no puede exceder los 200 caracteres")
    private String location;

    @NotNull(message = "El tipo de entrevista es requerido")
    private InterviewType interviewType;

    private String notes;
}

