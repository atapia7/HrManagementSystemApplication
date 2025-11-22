package com.upc.hrsystem.infrastructure.DTOs.HiringTeam;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateHiringTeamRequest {
    @Size(max = 150, message = "Team name must not exceed 150 characters")
    private String name;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    @Min(value = 1, message = "Max members must be at least 1")
    private Integer maxMembers;

    @Email(message = "Contact email should be valid")
    @Size(max = 100, message = "Contact email must not exceed 100 characters")
    private String contactEmail;

    private Long teamLeadId;

    private Boolean isActive;
}
