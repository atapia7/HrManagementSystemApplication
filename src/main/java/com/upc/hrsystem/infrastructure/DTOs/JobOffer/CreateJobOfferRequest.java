package com.upc.hrsystem.infrastructure.DTOs.JobOffer;

import com.upc.hrsystem.domain.enums.SalaryPeriod;
import jakarta.validation.constraints.*;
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
public class CreateJobOfferRequest {
    @NotNull(message = "Application ID is required")
    private Long applicationId;

    @NotNull(message = "Offered salary is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Offered salary must be greater than 0")
    private BigDecimal offeredSalary;

    @NotBlank(message = "Salary currency is required")
    @Size(max = 3, message = "Currency must be 3 characters")
    private String salaryCurrency;

    @NotNull(message = "Salary period is required")
    private SalaryPeriod salaryPeriod;

    @DecimalMin(value = "0.0", message = "Variable compensation must be non-negative")
    private BigDecimal variableCompensation;

    @Size(max = 2000, message = "Benefits must not exceed 2000 characters")
    private String benefits;

    @NotNull(message = "Proposed start date is required")
    @Future(message = "Start date must be in the future")
    private LocalDate proposedStartDate;

    @Size(max = 200, message = "Work location must not exceed 200 characters")
    private String workLocation;

    private Boolean allowsRemoteWork;

    @Min(value = 0, message = "Remote work percentage must be between 0 and 100")
    @Max(value = 100, message = "Remote work percentage must be between 0 and 100")
    private Integer remoteWorkPercentage;

    @Size(max = 5000, message = "Terms and conditions must not exceed 5000 characters")
    private String termsAndConditions;

    @Min(value = 1, message = "Contract duration must be at least 1 month")
    private Integer contractDurationMonths;

    @Min(value = 0, message = "Probation period must be non-negative")
    private Integer probationPeriodDays;

    @Min(value = 0, message = "Annual leave days must be non-negative")
    private Integer annualLeaveDays;

    @Future(message = "Expiration date must be in the future")
    private LocalDateTime expiresAt;

    @Size(max = 2000, message = "Internal notes must not exceed 2000 characters")
    private String internalNotes;

    private Long createdById;
}
