package com.upc.hrsystem.application.Company.Command;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class DeleteCompanyCommand {
    Long companyId;
}
