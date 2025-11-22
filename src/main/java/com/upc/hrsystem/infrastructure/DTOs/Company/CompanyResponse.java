package com.upc.hrsystem.infrastructure.DTOs.Company;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.enums.IndustryType;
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
    IndustryType industryType;
    Integer numberOfEmployees;
    Integer foundedYear;
    String logoPath;
    boolean isActive;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;

    public static CompanyResponse from(Company company) {
        return CompanyResponse.builder()
                .id(company.getId())
                .name(company.getName())
                .description(company.getDescription())
                .website(company.getWebsite())
                .phoneNumber(company.getPhoneNumber())
                .email(company.getEmail())
                .address(company.getAddress())
                .industryType(company.getIndustryType())
                .numberOfEmployees(company.getNumberOfEmployees())
                .foundedYear(company.getFoundedYear())
                .logoPath(company.getLogoPath())
                .isActive(company.isActive())
                .createdAt(company.getCreatedAt())
                .updatedAt(company.getUpdatedAt())
                .build();
    }
}
