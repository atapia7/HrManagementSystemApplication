package com.upc.hrsystem.infrastructure.DTOs.Application;

import com.upc.hrsystem.domain.enums.ApplicationStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateApplicationRequest {
    private ApplicationStatus status;

    private Long reviewedById;

    @Size(max = 2000, message = "Notes must not exceed 2000 characters")
    private String notes;

    @Min(value = 0, message = "Matching score must be non-negative")
    @Max(value = 100, message = "Matching score must not exceed 100")
    private Integer matchingScore;

    private Long currentStageId;
}
