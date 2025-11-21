package com.upc.hrsystem.infrastructure.DTOs.UserActionHistory;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.domain.enums.UserActionType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class UserActionHistoryResponse {
    Long id;
    Long userId;
    String userName;
    UserActionType actionType;
    String entityType;
    Long entityId;
    String description;
    String oldValues;
    String newValues;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime actionDate;

    String ipAddress;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;

    public static UserActionHistoryResponse from(UserActionHistory history) {
        return UserActionHistoryResponse.builder()
                .id(history.getId())
                .userId(history.getUser() != null ? history.getUser().getId() : null)
                .userName(history.getUser() != null ? 
                    history.getUser().getFirstName() + " " + history.getUser().getLastName() : null)
                .actionType(history.getActionType())
                .entityType(history.getEntityType())
                .entityId(history.getEntityId())
                .description(history.getDescription())
                .oldValues(history.getOldValues())
                .newValues(history.getNewValues())
                .actionDate(history.getActionDate())
                .ipAddress(history.getIpAddress())
                .createAt(history.getCreateAt())
                .updateAt(history.getUpdateAt())
                .build();
    }
}

