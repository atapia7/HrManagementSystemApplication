package com.upc.hrsystem.infrastructure.DTOs.Location;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeleteLocationRequest {

    @NotBlank(message = "EL id no puede estar vacía")
    public Long id;

}