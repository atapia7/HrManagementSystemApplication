package com.upc.hrsystem.infrastructure.DTOs.HiringTeam;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HiringTeamFilter {
    String name;
    Long companyId;
    Long teamLeadId;
    Boolean isActive;
}
