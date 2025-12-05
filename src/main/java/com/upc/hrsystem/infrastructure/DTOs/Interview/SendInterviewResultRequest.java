package com.upc.hrsystem.infrastructure.DTOs.Interview;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendInterviewResultRequest {

    @NotNull(message = "Interview ID is required")
    private Long interviewId;

    private String customMessage;  // Mensaje personalizado del reclutador (opcional)
}

