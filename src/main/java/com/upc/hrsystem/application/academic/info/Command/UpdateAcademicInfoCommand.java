package com.upc.hrsystem.application.academic.info.Command;

import com.upc.hrsystem.domain.enums.EducationLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
@AllArgsConstructor
public class UpdateAcademicInfoCommand {
    Long academicInfoId;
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
