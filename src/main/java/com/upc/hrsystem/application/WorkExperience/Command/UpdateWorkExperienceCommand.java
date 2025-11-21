package com.upc.hrsystem.application.WorkExperience.Command;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class UpdateWorkExperienceCommand {
    Long workExperienceId;
    String companyName;
    String position;
    LocalDate startDate;
    LocalDate endDate;
    Boolean isCurrentJob;
    String description;
    String location;
}

