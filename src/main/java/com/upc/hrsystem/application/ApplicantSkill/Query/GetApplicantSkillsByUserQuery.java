package com.upc.hrsystem.application.ApplicantSkill.Query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetApplicantSkillsByUserQuery {
    private Long appUserId;
}
