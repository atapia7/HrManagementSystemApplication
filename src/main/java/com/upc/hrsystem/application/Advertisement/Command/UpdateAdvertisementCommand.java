package com.upc.hrsystem.application.Advertisement.Command;

import com.upc.hrsystem.domain.enums.JobType;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UpdateAdvertisementCommand {
    Long advertisementId;
    String title;
    Boolean status;
    String description;
    Long categoryId;
    Long locationId;
    JobType jobType;
    Long recruiterId;
    Long companyId;
}

