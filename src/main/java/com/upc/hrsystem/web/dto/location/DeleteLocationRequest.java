package com.upc.hrsystem.web.dto.location;

import jakarta.validation.constraints.NotBlank;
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