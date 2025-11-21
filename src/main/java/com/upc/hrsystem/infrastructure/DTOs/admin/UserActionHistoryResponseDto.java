package com.upc.hrsystem.infrastructure.DTOs.admin;

import com.upc.hrsystem.domain.enums.UserActionType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserActionHistoryResponseDto {

    private Long id;

    private Long userId;
    private String username;

    private UserActionType actionType;

    private String entityType;
    private Long entityId;

    private String description;

    private LocalDateTime actionDate;

    private String ipAddress;
}
