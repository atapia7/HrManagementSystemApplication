package com.upc.hrsystem.web.dto.job.posting;

import com.upc.hrsystem.domain.enums.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobPostingFilter {
    Long companyId;
    Long categoryId;
    Long locationId;
    JobPostingStatus status;
    EmploymentType employmentType;
    ExperienceLevel experienceLevel;
    EducationLevel minimumEducation;
    BigDecimal salaryMin;
    BigDecimal salaryMax;
    Long recruiterId;
    Long hiringTeamId;
}
