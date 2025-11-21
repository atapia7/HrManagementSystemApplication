package com.upc.hrsystem.infrastructure.DTOs.AdvertisementAppUser;

import com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus;
import com.upc.hrsystem.domain.enums.MilitaryStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAdvertisementAppUserRequest {

    @NotNull(message = "El anuncio es requerido")
    private Long advertisementId;

    @NotNull(message = "El usuario es requerido")
    private Long appUserId;

    @NotNull(message = "El estado es requerido")
    private AdvertisementAppUserStatus status;

    @NotNull(message = "El estado militar es requerido")
    private MilitaryStatus militaryStatus;

    private LocalDateTime endDate;

    @NotNull(message = "La experiencia laboral es requerida")
    @Min(value = 0, message = "La experiencia laboral no puede ser negativa")
    private Integer workExperience;

    @NotBlank(message = "La ruta del CV es requerida")
    @Size(max = 400, message = "La ruta del CV no puede exceder los 400 caracteres")
    private String cvPath;
}

