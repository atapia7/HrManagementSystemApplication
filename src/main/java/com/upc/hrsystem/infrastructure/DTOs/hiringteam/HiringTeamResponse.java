package com.upc.hrsystem.infrastructure.DTOs.hiringteam;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HiringTeamResponse {
    private Long id;
    private String name;
    private String description;
    private Set<TeamMemberDto> members;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TeamMemberDto {
        private Long userId;
        private String userName;
        private String email;
        private String role;
    }
}
