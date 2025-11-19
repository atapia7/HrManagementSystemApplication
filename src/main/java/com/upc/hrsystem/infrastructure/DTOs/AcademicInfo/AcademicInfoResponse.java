package com.upc.hrsystem.infrastructure.DTOs.AcademicInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Value
@Builder
public class AcademicInfoResponse {
    Long id;

    // Clave foránea del usuario (necesario para el frontend)
    Long appUserId;

    String institutionName;
    String degree;
    String fieldOfStudy;
    LocalDate startDate;
    LocalDate endDate;
    Boolean isCompleted;
    String description;
    String grade;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDateTime updateAt;

    public static AcademicInfoResponse from(AcademicInfo info) {
        Long userId = (info.getAppUser() != null) ? info.getAppUser().getId() : null;

        return AcademicInfoResponse.builder()
                .id(info.getId())
                .appUserId(userId) // Obtenemos el ID de la entidad relacionada
                .institutionName(info.getInstitutionName())
                .degree(info.getDegree())
                .fieldOfStudy(info.getFieldOfStudy())
                .startDate(info.getStartDate())
                .endDate(info.getEndDate())
                .isCompleted(info.getIsCompleted())
                .description(info.getDescription())
                .grade(info.getGrade())
                .createAt(info.getCreateAt())
                .updateAt(info.getUpdateAt())
                .build();
    }
}
