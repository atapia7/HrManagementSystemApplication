package com.upc.hrsystem.infrastructure.DTOs.Application;

import com.upc.hrsystem.domain.enums.ApplicationSource;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateApplicationRequest {
    @NotNull(message = "Job posting ID is required")
    private Long jobPostingId;

    @NotNull(message = "User ID is required")
    private Long appUserId;

    @NotNull(message = "Application source is required")
    private ApplicationSource source;

    @Size(max = 5000, message = "Cover letter must not exceed 5000 characters")
    private String coverLetter;

    @Size(max = 500, message = "CV path must not exceed 500 characters")
    private String cvPath;

    @Min(value = 0, message = "Years of experience must be non-negative")
    private Integer yearsOfExperience;
}
