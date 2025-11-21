package com.upc.hrsystem.infrastructure.DTOs.joboffer;

import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.domain.enums.SalaryPeriod;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Size;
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
public class UpdateJobOfferRequest {
    
    @Size(max = 200, message = "Position title must not exceed 200 characters")
    private String positionTitle;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be positive")
    private BigDecimal salary;
    
    private SalaryPeriod salaryPeriod;
    
    private String benefits;
    
    @Future(message = "Start date must be in the future")
    private LocalDate startDate;
    
    @Future(message = "Offer expiry date must be in the future")
    private LocalDate offerExpiryDate;
    
    private String additionalTerms;
    
    private OfferStatus status;
    
    private String responseNotes;
}
