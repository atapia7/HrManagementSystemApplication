package com.upc.hrsystem.application.WorkExperience.Command;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class CreateWorkExperienceCommand {
    Long appUserId;
    String companyName;
    String position;
    LocalDate startDate;
    LocalDate endDate;
    Boolean isCurrentJob;
    String description;
    String location;
}

