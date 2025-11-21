package com.upc.hrsystem.infrastructure.DTOs.UserActionHistory;

import com.upc.hrsystem.domain.enums.UserActionType;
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
public class CreateUserActionHistoryRequest {

    @NotNull(message = "El usuario es requerido")
    private Long userId;

    @NotNull(message = "El tipo de acción es requerido")
    private UserActionType actionType;

    @NotBlank(message = "El tipo de entidad es requerido")
    @Size(max = 200, message = "El tipo de entidad no puede exceder los 200 caracteres")
    private String entityType;

    private Long entityId;

    private String description;

    private String oldValues;

    private String newValues;

    private LocalDateTime actionDate;

    @Size(max = 50, message = "La dirección IP no puede exceder los 50 caracteres")
    private String ipAddress;
}

