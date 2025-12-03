package com.upc.hrsystem.application.job.posting.Command;

import com.upc.hrsystem.domain.enums.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;

@Value
@Builder
@AllArgsConstructor
public class UpdateJobPostingCommand {
    Long jobPostingId;
    String title;
    String description;
    String requirements;
    String responsibilities;
    String benefits;
    Long categoryId;
    Long locationId;
    EmploymentType employmentType;
    ExperienceLevel experienceLevel;
    EducationLevel minimumEducation;
    BigDecimal salaryMin;
    BigDecimal salaryMax;
    SalaryPeriod salaryPeriod;
    Integer vacancies;
    LocalDate applicationDeadline;
}
