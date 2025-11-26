package com.upc.hrsystem.application.JobOffer.Command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
@AllArgsConstructor
public class UpdateSalaryCommand {
    Long offerId;
    BigDecimal offeredSalary;
    BigDecimal variableCompensation;
}
