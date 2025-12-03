package com.upc.hrsystem.application.academic.info.Command;

import com.upc.hrsystem.domain.enums.EducationLevel;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class CreateAcademicInfoCommand {
    Long appUserId;
    String institutionName;
    String degree;
    String fieldOfStudy;
    EducationLevel educationLevel;
    LocalDate startDate;
    LocalDate endDate;
    Boolean isCurrentlyEnrolled;
    String description;
    String achievements;
    String grade;
}
