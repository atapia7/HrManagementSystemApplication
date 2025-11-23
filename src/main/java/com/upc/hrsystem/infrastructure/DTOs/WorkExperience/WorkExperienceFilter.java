package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import com.upc.hrsystem.domain.enums.EmploymentType;
import com.upc.hrsystem.domain.enums.IndustryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkExperienceFilter {
    Long appUserId;
    String companyName;
    EmploymentType employmentType;
    IndustryType industryType;
    Boolean isCurrentJob;
}
