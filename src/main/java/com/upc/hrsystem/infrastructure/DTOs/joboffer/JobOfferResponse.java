package com.upc.hrsystem.infrastructure.DTOs.joboffer;

import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.domain.enums.SalaryPeriod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobOfferResponse {
    private Long id;
    private Long applicationId;
    private String candidateName;
    private String positionTitle;
    private BigDecimal salary;
    private SalaryPeriod salaryPeriod;
    private String benefits;
    private LocalDate startDate;
    private LocalDate offerExpiryDate;
    private String additionalTerms;
    private OfferStatus status;
    private Long offeredByUserId;
    private String offeredByUserName;
    private LocalDateTime offeredDate;
    private LocalDateTime respondedDate;
    private String responseNotes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
