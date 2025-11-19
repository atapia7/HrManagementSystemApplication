package com.upc.hrsystem.infrastructure.DTOs.Location;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateLocationRequest {

    @NotBlank(message = "La ciudad no puede estar vacía")
    @Size(max = 100, message = "La ciudad no puede exceder los 100 caracteres")
    private String city;

    @Size(max = 100, message = "El estado/provincia no puede exceder los 100 caracteres")
    private String state;

    @Size(max = 100, message = "El país no puede exceder los 100 caracteres")
    private String country;

    @Size(max = 255, message = "La dirección no puede exceder los 255 caracteres")
    private String address;

    @Size(max = 20, message = "El código postal no puede exceder los 20 caracteres")
    private String postalCode;
}