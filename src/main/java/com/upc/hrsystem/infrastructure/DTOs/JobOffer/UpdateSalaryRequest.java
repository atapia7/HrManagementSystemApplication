package com.upc.hrsystem.infrastructure.DTOs.JobOffer;

import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSalaryRequest {
    @DecimalMin(value = "0.0", inclusive = false, message = "Offered salary must be greater than 0")
    private BigDecimal offeredSalary;

    @DecimalMin(value = "0.0", message = "Variable compensation must be non-negative")
    private BigDecimal variableCompensation;
}
