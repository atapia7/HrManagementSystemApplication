package com.upc.hrsystem.infrastructure.DTOs.applicationstatushistory;

import com.upc.hrsystem.domain.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationStatusHistoryResponse {
    private Long id;
    private Long applicationId;
    private ApplicationStatus fromStatus;
    private ApplicationStatus toStatus;
    private String reason;
    private String comments;
    private Long changedByUserId;
    private String changedByUserName;
    private Long recruitmentStageId;
    private String recruitmentStageName;
    private boolean isAutomated;
    private LocalDateTime changedAt;
}
