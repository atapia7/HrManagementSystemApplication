package com.upc.hrsystem.infrastructure.DTOs.Advertisement;

import com.upc.hrsystem.domain.enums.JobType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAdvertisementRequest {
    private String title;
    private Boolean status;
    private String description;
    private Long categoryId;
    private Long locationId;
    private JobType jobType;
    private Long recruiterId;
    private Long companyId;
}

