package com.upc.hrsystem.infrastructure.DTOs.institutional;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class InstitutionalInfoResponseDto {

    private Long id;

    private String companyName;
    private String slogan;
    private String description;
    private String logoUrl;
    private String primaryColor;
    private String secondaryColor;
    private String contactEmail;
    private String contactPhone;
    private String address;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
