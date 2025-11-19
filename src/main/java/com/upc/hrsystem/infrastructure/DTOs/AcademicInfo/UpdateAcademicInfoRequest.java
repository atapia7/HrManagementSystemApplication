package com.upc.hrsystem.infrastructure.DTOs.AcademicInfo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAcademicInfoRequest {
    @NotNull(message = "El ID del usuario es obligatorio para el registro académico.")
    private Long appUserId;

    @NotBlank(message = "El nombre de la institución es obligatorio.")
    @Size(max = 200, message = "El nombre de la institución no debe exceder los 200 caracteres.")
    private String institutionName;

    @NotBlank(message = "El título obtenido (degree) es obligatorio.")
    @Size(max = 200, message = "El título no debe exceder los 200 caracteres.")
    private String degree;

    // --- Campos Opcionales/Actualizables ---

    @Size(max = 100, message = "El campo de estudio no debe exceder los 100 caracteres.")
    private String fieldOfStudy;

    @PastOrPresent(message = "La fecha de inicio no puede ser futura.")
    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean isCompleted;

    @Size(max = 2000, message = "La descripción no debe exceder los 2000 caracteres.")
    private String description;

    @Size(max = 50, message = "La calificación no debe exceder los 50 caracteres.")
    private String grade;
}