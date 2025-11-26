package com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory;

import com.upc.hrsystem.domain.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStatusHistoryFilter {
    private Long applicationId;
    private ApplicationStatus fromStatus;
    private ApplicationStatus toStatus;
    private Long changedByUserId;
    private Boolean isAutomated;
    private LocalDateTime changedAfter;
    private LocalDateTime changedBefore;
}
