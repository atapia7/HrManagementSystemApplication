package com.upc.hrsystem.application.hiring.team.Command;

import lombok.Builder;
import lombok.Value;

import java.util.Set;

@Value
@Builder
public class CreateHiringTeamCommand {
    String name;
    String description;
    Long companyId;
    Long teamLeadId;
    Integer maxMembers;
    String contactEmail;
    Long createdById;
    Set<Long> memberIds;
}
