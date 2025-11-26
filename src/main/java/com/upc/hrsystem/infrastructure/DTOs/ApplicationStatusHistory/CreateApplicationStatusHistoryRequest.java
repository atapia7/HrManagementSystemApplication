package com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory;

import com.upc.hrsystem.domain.enums.ApplicationStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateApplicationStatusHistoryRequest {
    
    @NotNull(message = "Application ID is required")
    private Long applicationId;
    
    private ApplicationStatus fromStatus;
    
    @NotNull(message = "New status (toStatus) is required")
    private ApplicationStatus toStatus;
    
    @Size(max = 5000, message = "Reason must not exceed 5000 characters")
    private String reason;
    
    @Size(max = 5000, message = "Comments must not exceed 5000 characters")
    private String comments;
    
    private Long changedByUserId;
    
    private Long recruitmentStageId;
    
    private boolean isAutomated;
}
