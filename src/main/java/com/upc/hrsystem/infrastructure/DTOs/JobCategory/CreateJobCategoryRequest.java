package com.upc.hrsystem.infrastructure.DTOs.JobCategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateJobCategoryRequest {
    @NotBlank(message = "El nombre de la categoría es obligatorio.")
    String name;
}
