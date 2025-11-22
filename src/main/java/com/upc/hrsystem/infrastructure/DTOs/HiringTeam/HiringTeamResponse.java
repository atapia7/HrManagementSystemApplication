package com.upc.hrsystem.infrastructure.DTOs.HiringTeam;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.HiringTeam;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

@Value
@Builder
public class HiringTeamResponse {
    Long id;
    String name;
    String description;
    Long companyId;
    String companyName;
    Long teamLeadId;
    String teamLeadName;
    Set<MemberInfo> members;
    boolean isActive;
    Integer maxMembers;
    String contactEmail;
    Integer activeJobPostingsCount;
    Long createdById;
    String createdByName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;
    Integer memberCount;
    Boolean isFull;

    @Value
    @Builder
    public static class MemberInfo {
        Long id;
        String name;
        String email;
    }

    public static HiringTeamResponse from(HiringTeam team) {
        return HiringTeamResponse.builder()
                .id(team.getId())
                .name(team.getName())
                .description(team.getDescription())
                .companyId(team.getCompany().getId())
                .companyName(team.getCompany().getName())
                .teamLeadId(team.getTeamLead() != null ? team.getTeamLead().getId() : null)
                .teamLeadName(team.getTeamLead() != null ? 
                    team.getTeamLead().getFirstName() + " " + team.getTeamLead().getLastName() : null)
                .members(team.getMembers().stream()
                    .map(member -> MemberInfo.builder()
                        .id(member.getId())
                        .name(member.getFirstName() + " " + member.getLastName())
                        .email(member.getEmail())
                        .build())
                    .collect(Collectors.toSet()))
                .isActive(team.isActive())
                .maxMembers(team.getMaxMembers())
                .contactEmail(team.getContactEmail())
                .activeJobPostingsCount(team.getActiveJobPostingsCount())
                .createdById(team.getCreatedBy() != null ? team.getCreatedBy().getId() : null)
                .createdByName(team.getCreatedBy() != null ? 
                    team.getCreatedBy().getFirstName() + " " + team.getCreatedBy().getLastName() : null)
                .createdAt(team.getCreatedAt())
                .updatedAt(team.getUpdatedAt())
                .memberCount(team.getMemberCount())
                .isFull(team.isFull())
                .build();
    }
}
