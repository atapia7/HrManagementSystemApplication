package com.upc.hrsystem.application.AcademicInfo.Command;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class UpdateAcademicInfoCommand {
    Long id;
    Long appUserId;
    String institutionName;
    String degree;
    String fieldOfStudy;
    LocalDate startDate;
    LocalDate endDate;
    Boolean isCompleted;
    String description;
    String grade;
}
