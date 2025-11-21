package com.upc.hrsystem.infrastructure.DTOs.Advertisement;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.Advertisement;
import com.upc.hrsystem.domain.enums.JobType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class AdvertisementResponse {
    Long id;
    String title;
    Boolean status;
    String description;
    Long categoryId;
    String categoryName;
    Long locationId;
    String locationCity;
    String locationCountry;
    JobType jobType;
    Long recruiterId;
    String recruiterName;
    Long companyId;
    String companyName;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;

    public static AdvertisementResponse from(Advertisement advertisement) {
        return AdvertisementResponse.builder()
                .id(advertisement.getId())
                .title(advertisement.getTitle())
                .status(advertisement.getStatus())
                .description(advertisement.getDescription())
                .categoryId(advertisement.getCategory() != null ? advertisement.getCategory().getId() : null)
                .categoryName(advertisement.getCategory() != null ? advertisement.getCategory().getName() : null)
                .locationId(advertisement.getLocation() != null ? advertisement.getLocation().getId() : null)
                .locationCity(advertisement.getLocation() != null ? advertisement.getLocation().getCity() : null)
                .locationCountry(advertisement.getLocation() != null ? advertisement.getLocation().getCountry() : null)
                .jobType(advertisement.getJobType())
                .recruiterId(advertisement.getRecruiter() != null ? advertisement.getRecruiter().getId() : null)
                .recruiterName(advertisement.getRecruiter() != null ? 
                    advertisement.getRecruiter().getFirstName() + " " + advertisement.getRecruiter().getLastName() : null)
                .companyId(advertisement.getCompany() != null ? advertisement.getCompany().getId() : null)
                .companyName(advertisement.getCompany() != null ? advertisement.getCompany().getName() : null)
                .createAt(advertisement.getCreateAt())
                .updateAt(advertisement.getUpdateAt())
                .build();
    }
}

