package com.upc.hrsystem.application.application.status.history.Command;

import com.upc.hrsystem.domain.enums.ApplicationStatus;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateApplicationStatusHistoryCommand {
    Long applicationId;
    ApplicationStatus fromStatus;
    ApplicationStatus toStatus;
    String reason;
    String comments;
    Long changedByUserId;
    Long recruitmentStageId;
    boolean isAutomated;
}
