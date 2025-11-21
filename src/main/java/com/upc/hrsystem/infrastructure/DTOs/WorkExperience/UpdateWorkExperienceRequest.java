package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateWorkExperienceRequest {

    @Size(max = 200, message = "El nombre de la empresa no puede exceder los 200 caracteres")
    private String companyName;

    @Size(max = 200, message = "El puesto no puede exceder los 200 caracteres")
    private String position;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isCurrentJob;

    private String description;

    @Size(max = 100, message = "La ubicación no puede exceder los 100 caracteres")
    private String location;
}

