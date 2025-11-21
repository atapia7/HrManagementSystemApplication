package com.upc.hrsystem.infrastructure.DTOs.Company;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Company;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CompanyResponse {
    Long id;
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

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;

    public static CompanyResponse from(Company company) {
        return CompanyResponse.builder()
                .id(company.getId())
                .name(company.getName())
                .description(company.getDescription())
                .website(company.getWebsite())
                .phoneNumber(company.getPhoneNumber())
                .email(company.getEmail())
                .address(company.getAddress())
                .industry(company.getIndustry())
                .numberOfEmployees(company.getNumberOfEmployees())
                .status(company.getStatus())
                .logoPath(company.getLogoPath())
                .createAt(company.getCreateAt())
                .updateAt(company.getUpdateAt())
                .build();
    }
}

