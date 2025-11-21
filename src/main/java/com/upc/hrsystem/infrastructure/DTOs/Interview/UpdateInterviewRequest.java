package com.upc.hrsystem.infrastructure.DTOs.Interview;

import com.upc.hrsystem.domain.enums.InterviewType;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateInterviewRequest {

    private LocalDateTime scheduledDate;

    @Size(max = 200, message = "La ubicación no puede exceder los 200 caracteres")
    private String location;

    private InterviewType interviewType;

    private String notes;

    private Boolean isCompleted;

    private LocalDateTime completedDate;

    private String feedback;

    private Boolean notificationSent;
}

