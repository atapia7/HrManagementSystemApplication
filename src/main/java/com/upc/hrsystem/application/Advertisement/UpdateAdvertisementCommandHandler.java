package com.upc.hrsystem.application.Advertisement;

import com.upc.hrsystem.application.Advertisement.Command.UpdateAdvertisementCommand;
import com.upc.hrsystem.domain.entity.Advertisement;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Company;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.entity.Location;
import com.upc.hrsystem.domain.repository.AdvertisementRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.CompanyRepository;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import com.upc.hrsystem.domain.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateAdvertisementCommandHandler {
    private final AdvertisementRepository repository;
    private final LocationRepository locationRepository;
    private final JobCategoryRepository categoryRepository;
    private final AppUserRepository appUserRepository;
    private final CompanyRepository companyRepository;

    public void handle(UpdateAdvertisementCommand cmd) {
        Advertisement advertisement = repository.findById(cmd.getAdvertisementId())
                .orElseThrow(() -> new IllegalArgumentException("Advertisement not found"));

        Location location = advertisement.getLocation();
        if (cmd.getLocationId() != null) {
            location = locationRepository.findById(cmd.getLocationId())
                    .orElseThrow(() -> new IllegalArgumentException("Location not found with id: " + cmd.getLocationId()));
        }

        Company company = advertisement.getCompany();
        if (cmd.getCompanyId() != null) {
            company = companyRepository.findById(cmd.getCompanyId())
                    .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + cmd.getCompanyId()));
        }

        JobCategory category = advertisement.getCategory();
        if (cmd.getCategoryId() != null) {
            category = categoryRepository.findById(cmd.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("JobCategory not found with id: " + cmd.getCategoryId()));
        }

        AppUser recruiter = advertisement.getRecruiter();
        if (cmd.getRecruiterId() != null) {
            recruiter = appUserRepository.findById(cmd.getRecruiterId())
                    .orElseThrow(() -> new IllegalArgumentException("Recruiter not found with id: " + cmd.getRecruiterId()));
        }

        advertisement.update(
                cmd.getTitle(),
                cmd.getStatus(),
                cmd.getDescription(),
                category,
                location,
                cmd.getJobType(),
                recruiter,
                company
        );

        repository.save(advertisement);
    }
}

