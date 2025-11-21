package com.upc.hrsystem.application.UserActionHistory.Command;

import com.upc.hrsystem.domain.enums.UserActionType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CreateUserActionHistoryCommand {
    Long userId;
    UserActionType actionType;
    String entityType;
    Long entityId;
    String description;
    String oldValues;
    String newValues;
    LocalDateTime actionDate;
    String ipAddress;
}

