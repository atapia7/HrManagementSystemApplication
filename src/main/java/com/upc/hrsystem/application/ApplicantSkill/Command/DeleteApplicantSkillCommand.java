package com.upc.hrsystem.application.ApplicantSkill.Command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeleteApplicantSkillCommand {
    private Long id;
}
