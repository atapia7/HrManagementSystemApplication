package com.upc.hrsystem.infrastructure.DTOs.WorkExperience;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateWorkExperienceRequest {

    @NotNull(message = "El usuario es requerido")
    private Long appUserId;

    @NotBlank(message = "El nombre de la empresa no puede estar vacío")
    @Size(max = 200, message = "El nombre de la empresa no puede exceder los 200 caracteres")
    private String companyName;

    @NotBlank(message = "El puesto no puede estar vacío")
    @Size(max = 200, message = "El puesto no puede exceder los 200 caracteres")
    private String position;

    @NotNull(message = "La fecha de inicio es requerida")
    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isCurrentJob;

    private String description;

    @Size(max = 100, message = "La ubicación no puede exceder los 100 caracteres")
    private String location;
}

