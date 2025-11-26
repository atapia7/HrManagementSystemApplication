package com.upc.hrsystem.infrastructure.DTOs.AcademicInfo;

import com.upc.hrsystem.domain.enums.EducationLevel;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAcademicInfoRequest {
    @Size(max = 200, message = "Institution name must not exceed 200 characters")
    private String institutionName;

    @Size(max = 200, message = "Degree must not exceed 200 characters")
    private String degree;

    @Size(max = 100, message = "Field of study must not exceed 100 characters")
    private String fieldOfStudy;

    private EducationLevel educationLevel;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isCurrentlyEnrolled;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    @Size(max = 1000, message = "Achievements must not exceed 1000 characters")
    private String achievements;

    @Size(max = 50, message = "Grade must not exceed 50 characters")
    private String grade;
}
