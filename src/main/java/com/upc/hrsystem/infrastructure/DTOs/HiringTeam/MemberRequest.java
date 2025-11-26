package com.upc.hrsystem.infrastructure.DTOs.HiringTeam;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberRequest {
    @NotNull(message = "User ID is required")
    private Long userId;
}
