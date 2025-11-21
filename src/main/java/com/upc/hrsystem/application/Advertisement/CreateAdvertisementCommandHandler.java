package com.upc.hrsystem.application.Advertisement;

import com.upc.hrsystem.application.Advertisement.Command.CreateAdvertisementCommand;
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
import com.upc.hrsystem.domain.service.AdvertisementDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateAdvertisementCommandHandler {
    private final AdvertisementRepository repository;
    private final LocationRepository locationRepository;
    private final JobCategoryRepository categoryRepository;
    private final AppUserRepository appUserRepository;
    private final CompanyRepository companyRepository;
    private final AdvertisementDomainService domainService;

    public Long handle(CreateAdvertisementCommand cmd) {
        domainService.validateTitle(cmd.getTitle());
        domainService.validateDescription(cmd.getDescription());
        domainService.validateLocationId(cmd.getLocationId());
        domainService.validateJobType(cmd.getJobType());
        domainService.validateCompanyId(cmd.getCompanyId());
        Location location = locationRepository.findById(cmd.getLocationId())
                .orElseThrow(() -> new IllegalArgumentException("Location not found with id: " + cmd.getLocationId()));

        Company company = companyRepository.findById(cmd.getCompanyId())
                .orElseThrow(() -> new IllegalArgumentException("Company not found with id: " + cmd.getCompanyId()));

        JobCategory category = null;
        if (cmd.getCategoryId() != null) {
            category = categoryRepository.findById(cmd.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("JobCategory not found with id: " + cmd.getCategoryId()));
        }

        AppUser recruiter = null;
        if (cmd.getRecruiterId() != null) {
            recruiter = appUserRepository.findById(cmd.getRecruiterId())
                    .orElseThrow(() -> new IllegalArgumentException("Recruiter not found with id: " + cmd.getRecruiterId()));
        }

        Advertisement advertisement = Advertisement.create(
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

        return advertisement.getId();
    }
}

