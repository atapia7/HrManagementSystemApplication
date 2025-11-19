package com.upc.hrsystem.application.AcademicInfo;

import com.upc.hrsystem.application.AcademicInfo.Command.UpdateAcademicInfoCommand;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.service.AcademicInfoDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateAcademicInfoCommandHandler {
    private final AcademicInfoRepository repository;
    private final AcademicInfoDomainService domainService;
    private final AppUserRepository appUserRepository;

    public void handle(UpdateAcademicInfoCommand cmd) {
        AcademicInfo AcademicInfo = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("AcademicInfo not found"));

        domainService.validateAcademicInfoUniqueness(cmd.getAppUserId(),cmd.getDegree(),cmd.getInstitutionName());

        AppUser appUser = appUserRepository.findById(cmd.getAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("AppUser not found with ID: " + cmd.getAppUserId()));

        AcademicInfo.update(appUser,
                cmd.getInstitutionName(),
                cmd.getDegree(),
                cmd.getFieldOfStudy(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCompleted(),
                cmd.getDescription(),
                cmd.getGrade()
        );

        repository.save(AcademicInfo);
    }
}
