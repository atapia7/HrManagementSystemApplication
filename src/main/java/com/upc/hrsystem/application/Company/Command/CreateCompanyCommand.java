package com.upc.hrsystem.application.Company.Command;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateCompanyCommand {
    String name;
    String description;
    String website;
    String phoneNumber;
    String email;
    String address;
    String industry;
    Integer numberOfEmployees;
    Boolean status;
    String logoPath;
}

