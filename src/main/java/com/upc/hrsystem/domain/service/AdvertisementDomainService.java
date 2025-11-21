package com.upc.hrsystem.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdvertisementDomainService {

    public void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (title.length() > 200) {
            throw new IllegalArgumentException("Title cannot exceed 200 characters");
        }
    }

    public void validateDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description is required");
        }
    }

    public void validateLocationId(Long locationId) {
        if (locationId == null) {
            throw new IllegalArgumentException("Location is required");
        }
    }

    public void validateJobType(com.upc.hrsystem.domain.enums.JobType jobType) {
        if (jobType == null) {
            throw new IllegalArgumentException("JobType is required");
        }
    }

    public void validateCompanyId(Long companyId) {
        if (companyId == null) {
            throw new IllegalArgumentException("Company is required");
        }
    }
}

