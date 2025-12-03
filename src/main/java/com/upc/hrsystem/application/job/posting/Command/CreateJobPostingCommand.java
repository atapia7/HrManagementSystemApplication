package com.upc.hrsystem.application.job.posting.Command;

import com.upc.hrsystem.domain.enums.*;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;

@Value
@Builder
public class CreateJobPostingCommand {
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
    Long recruiterId;
    Long companyId;
    Long hiringTeamId;
}
