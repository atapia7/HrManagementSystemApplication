package com.upc.hrsystem.infrastructure.DTOs.recruitmentstage;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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
public class CreateRecruitmentStageRequest {
    
    @NotBlank(message = "Stage name is required")
    @Size(max = 100, message = "Stage name must not exceed 100 characters")
    private String name;
    
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;
    
    @NotNull(message = "Order index is required")
    @Min(value = 0, message = "Order index must be non-negative")
    private Integer orderIndex;
    
    @Min(value = 0, message = "Duration must be non-negative")
    private Integer estimatedDurationDays;
    
    @NotNull(message = "Job posting ID is required")
    private Long jobPostingId;
    
    private Long previousStageId;
    
    private Long nextStageId;
    
    @Builder.Default
    private Boolean isRequired = true;
}
