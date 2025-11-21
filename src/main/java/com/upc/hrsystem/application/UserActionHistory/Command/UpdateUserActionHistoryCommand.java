package com.upc.hrsystem.application.UserActionHistory.Command;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UpdateUserActionHistoryCommand {
    Long userActionHistoryId;
    String description;
    String oldValues;
    String newValues;
    String ipAddress;
}

