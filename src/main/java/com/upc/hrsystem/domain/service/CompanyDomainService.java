package com.upc.hrsystem.domain.service;

import com.upc.hrsystem.domain.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyDomainService {
    private final CompanyRepository repository;

    public void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        if (name.length() > 200) {
            throw new IllegalArgumentException("Company name cannot exceed 200 characters");
        }
    }

    public void validateNameUniqueness(String name) {
        if (name != null && !name.trim().isEmpty()) {
            if (repository.existsByName(name)) {
                throw new IllegalArgumentException("Company name already exists: " + name);
            }
        }
    }

    public void validateCompanyUniqueness(String name) {
        validateName(name);
        validateNameUniqueness(name);
    }

    public void validateDescription(String description) {
        if (description != null && description.length() > 500) {
            throw new IllegalArgumentException("Description cannot exceed 500 characters");
        }
    }

    public void validateWebsite(String website) {
        if (website != null && website.length() > 100) {
            throw new IllegalArgumentException("Website cannot exceed 100 characters");
        }
    }

    public void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber != null && phoneNumber.length() > 50) {
            throw new IllegalArgumentException("Phone number cannot exceed 50 characters");
        }
    }

    public void validateEmail(String email) {
        if (email != null && email.length() > 100) {
            throw new IllegalArgumentException("Email cannot exceed 100 characters");
        }
    }

    public void validateAddress(String address) {
        if (address != null && address.length() > 500) {
            throw new IllegalArgumentException("Address cannot exceed 500 characters");
        }
    }

    public void validateIndustry(String industry) {
        if (industry != null && industry.length() > 100) {
            throw new IllegalArgumentException("Industry cannot exceed 100 characters");
        }
    }

    public void validateNumberOfEmployees(Integer numberOfEmployees) {
        if (numberOfEmployees != null && numberOfEmployees < 0) {
            throw new IllegalArgumentException("Number of employees cannot be negative");
        }
    }

    public void validateLogoPath(String logoPath) {
        if (logoPath != null && logoPath.length() > 500) {
            throw new IllegalArgumentException("Logo path cannot exceed 500 characters");
        }
    }
}

