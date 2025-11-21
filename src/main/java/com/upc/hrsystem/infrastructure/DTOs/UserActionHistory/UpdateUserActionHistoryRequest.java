package com.upc.hrsystem.infrastructure.DTOs.UserActionHistory;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserActionHistoryRequest {

    private String description;

    private String oldValues;

    private String newValues;

    @Size(max = 50, message = "La dirección IP no puede exceder los 50 caracteres")
    private String ipAddress;
}

