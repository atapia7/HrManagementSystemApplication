package com.upc.hrsystem.infrastructure.DTOs.Company;

import com.upc.hrsystem.domain.enums.IndustryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyFilter {
    String name;
    IndustryType industryType;
    Boolean isActive;
}
