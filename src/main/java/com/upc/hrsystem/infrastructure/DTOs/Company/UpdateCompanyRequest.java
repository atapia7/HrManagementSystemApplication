package com.upc.hrsystem.infrastructure.DTOs.Company;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCompanyRequest {
    private String name;
    private String description;
    private String website;
    private String phoneNumber;
    private String email;
    private String address;
    private String industry;
    private Integer numberOfEmployees;
    private Boolean status;
    private String logoPath;
}

