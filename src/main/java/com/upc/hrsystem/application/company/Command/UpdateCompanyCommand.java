package com.upc.hrsystem.application.company.Command;

import com.upc.hrsystem.domain.enums.IndustryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class UpdateCompanyCommand {
    Long companyId;
    String name;
    String description;
    String website;
    String phoneNumber;
    String email;
    String address;
    IndustryType industryType;
    Integer numberOfEmployees;
    Integer foundedYear;
    String logoPath;
    Boolean isActive;
}
