package com.upc.hrsystem.infrastructure.DTOs.joboffer;

import com.upc.hrsystem.domain.enums.SalaryPeriod;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateJobOfferRequest {
    
    @NotNull(message = "Application ID is required")
    private Long applicationId;
    
    @NotBlank(message = "Position title is required")
    @Size(max = 200, message = "Position title must not exceed 200 characters")
    private String positionTitle;
    
    @NotNull(message = "Salary is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be positive")
    private BigDecimal salary;
    
    @NotNull(message = "Salary period is required")
    private SalaryPeriod salaryPeriod;
    
    private String benefits;
    
    @NotNull(message = "Start date is required")
    @Future(message = "Start date must be in the future")
    private LocalDate startDate;
    
    @Future(message = "Offer expiry date must be in the future")
    private LocalDate offerExpiryDate;
    
    private String additionalTerms;
    
    @NotNull(message = "Offered by user ID is required")
    private Long offeredByUserId;
}
