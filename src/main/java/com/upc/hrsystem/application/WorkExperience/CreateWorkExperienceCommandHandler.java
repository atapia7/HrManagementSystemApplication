package com.upc.hrsystem.application.WorkExperience;

import com.upc.hrsystem.application.WorkExperience.Command.CreateWorkExperienceCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import com.upc.hrsystem.domain.service.WorkExperienceDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateWorkExperienceCommandHandler {
    private final WorkExperienceRepository repository;
    private final AppUserRepository appUserRepository;
    private final WorkExperienceDomainService domainService;

    public Long handle(CreateWorkExperienceCommand cmd) {
        domainService.validateAppUserId(cmd.getAppUserId());
        domainService.validateCompanyName(cmd.getCompanyName());
        domainService.validatePosition(cmd.getPosition());
        domainService.validateStartDate(cmd.getStartDate());
        domainService.validateEndDate(cmd.getStartDate(), cmd.getEndDate(), cmd.getIsCurrentJob());
        domainService.validateLocation(cmd.getLocation());
        AppUser appUser = appUserRepository.findById(cmd.getAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("AppUser not found with id: " + cmd.getAppUserId()));

        WorkExperience workExperience = WorkExperience.create(
                appUser,
                cmd.getCompanyName(),
                cmd.getPosition(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCurrentJob(),
                cmd.getDescription(),
                cmd.getLocation()
        );

        repository.save(workExperience);

        return workExperience.getId();
    }
}

