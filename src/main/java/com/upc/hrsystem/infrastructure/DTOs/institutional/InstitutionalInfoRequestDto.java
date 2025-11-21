package com.upc.hrsystem.infrastructure.DTOs.institutional;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InstitutionalInfoRequestDto {

    private String companyName;
    private String slogan;
    private String description;
    private String logoUrl;
    private String primaryColor;
    private String secondaryColor;
    private String contactEmail;
    private String contactPhone;
    private String address;
}
