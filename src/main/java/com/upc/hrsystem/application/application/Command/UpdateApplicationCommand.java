package com.upc.hrsystem.application.application.Command;

import com.upc.hrsystem.domain.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class UpdateApplicationCommand {
    Long applicationId;
    ApplicationStatus status;
    Long reviewedById;
    String notes;
    Integer matchingScore;
    Long currentStageId;
}
