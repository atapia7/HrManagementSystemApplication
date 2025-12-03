package com.upc.hrsystem.application.hiring.team.Command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class UpdateHiringTeamCommand {
    Long teamId;
    String name;
    String description;
    Integer maxMembers;
    String contactEmail;
    Long teamLeadId;
    Boolean isActive;
}
