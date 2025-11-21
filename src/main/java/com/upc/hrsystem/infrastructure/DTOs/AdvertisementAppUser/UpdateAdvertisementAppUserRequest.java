package com.upc.hrsystem.infrastructure.DTOs.AdvertisementAppUser;

import com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus;
import com.upc.hrsystem.domain.enums.MilitaryStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAdvertisementAppUserRequest {

    private AdvertisementAppUserStatus status;

    private MilitaryStatus militaryStatus;

    private LocalDateTime endDate;

    @Min(value = 0, message = "La experiencia laboral no puede ser negativa")
    private Integer workExperience;

    @Size(max = 400, message = "La ruta del CV no puede exceder los 400 caracteres")
    private String cvPath;
}

