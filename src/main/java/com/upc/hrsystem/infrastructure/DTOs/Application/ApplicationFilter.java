package com.upc.hrsystem.infrastructure.DTOs.Application;

import com.upc.hrsystem.domain.enums.ApplicationSource;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationFilter {
    Long jobPostingId;
    Long appUserId;
    ApplicationStatus status;
    ApplicationSource source;
    Long reviewedById;
    Long currentStageId;
}
