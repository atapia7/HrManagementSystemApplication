package com.upc.hrsystem.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkExperienceDomainService {

    public void validateAppUserId(Long appUserId) {
        if (appUserId == null) {
            throw new IllegalArgumentException("AppUser is required");
        }
    }

    public void validateCompanyName(String companyName) {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        if (companyName.length() > 200) {
            throw new IllegalArgumentException("Company name cannot exceed 200 characters");
        }
    }

    public void validatePosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position is required");
        }
        if (position.length() > 200) {
            throw new IllegalArgumentException("Position cannot exceed 200 characters");
        }
    }

    public void validateStartDate(java.time.LocalDate startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("Start date is required");
        }
    }

    public void validateEndDate(java.time.LocalDate startDate, java.time.LocalDate endDate, Boolean isCurrentJob) {
        if (isCurrentJob != null && isCurrentJob && endDate != null) {
            throw new IllegalArgumentException("End date cannot be set for current job");
        }
        if (isCurrentJob != null && !isCurrentJob && endDate == null) {
            throw new IllegalArgumentException("End date is required for past jobs");
        }
        if (startDate != null && endDate != null && endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
    }

    public void validateLocation(String location) {
        if (location != null && location.length() > 100) {
            throw new IllegalArgumentException("Location cannot exceed 100 characters");
        }
    }
}

