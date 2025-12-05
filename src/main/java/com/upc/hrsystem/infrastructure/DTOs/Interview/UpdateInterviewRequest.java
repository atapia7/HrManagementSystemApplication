package com.upc.hrsystem.infrastructure.DTOs.Interview;

import com.upc.hrsystem.domain.enums.InterviewType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateInterviewRequest {
    private String interviewDate;      // Nueva fecha (opcional)
    private String interviewTime;      // Nueva hora (opcional)
    private Integer durationMinutes;   // Nueva duración (opcional)
    private InterviewType interviewType; // Nuevo tipo (opcional)
    private String notes;              // Notas (opcional)
    private String location;           // Ubicación (opcional)
}

