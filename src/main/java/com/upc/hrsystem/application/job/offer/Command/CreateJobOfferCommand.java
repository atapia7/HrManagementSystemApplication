package com.upc.hrsystem.application.job.offer.Command;

import com.upc.hrsystem.domain.enums.SalaryPeriod;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Value
@Builder
public class CreateJobOfferCommand {
    Long applicationId;
    BigDecimal offeredSalary;
    String salaryCurrency;
    SalaryPeriod salaryPeriod;
    BigDecimal variableCompensation;
    String benefits;
    LocalDate proposedStartDate;
    String workLocation;
    Boolean allowsRemoteWork;
    Integer remoteWorkPercentage;
    String termsAndConditions;
    Integer contractDurationMonths;
    Integer probationPeriodDays;
    Integer annualLeaveDays;
    LocalDateTime expiresAt;
    String internalNotes;
    Long createdById;
}
