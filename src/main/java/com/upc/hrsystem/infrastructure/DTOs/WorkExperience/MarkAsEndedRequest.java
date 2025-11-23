package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarkAsEndedRequest {
    @PastOrPresent(message = "End date must be in the past or present")
    private LocalDate endDate;
}
