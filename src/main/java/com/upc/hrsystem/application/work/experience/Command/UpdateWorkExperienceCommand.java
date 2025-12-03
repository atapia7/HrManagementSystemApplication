package com.upc.hrsystem.application.work.experience.Command;

import com.upc.hrsystem.domain.enums.EmploymentType;
import com.upc.hrsystem.domain.enums.IndustryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
@AllArgsConstructor
public class UpdateWorkExperienceCommand {
    Long workExperienceId;
    String companyName;
    String position;
    EmploymentType employmentType;
    IndustryType industryType;
    LocalDate startDate;
    LocalDate endDate;
    Boolean isCurrentJob;
    String responsibilities;
    String achievements;
    String location;
}
