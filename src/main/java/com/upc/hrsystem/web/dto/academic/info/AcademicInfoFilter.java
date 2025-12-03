package com.upc.hrsystem.web.dto.academic.info;

import com.upc.hrsystem.domain.enums.EducationLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcademicInfoFilter {
    Long appUserId;
    String degree;
    String institutionName;
    EducationLevel educationLevel;
    Boolean isCompleted;
    Boolean isCurrentlyEnrolled;
}
