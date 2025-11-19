package com.upc.hrsystem.application.AcademicInfo;

import com.upc.hrsystem.application.AcademicInfo.Command.CreateAcademicInfoCommand;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.service.AcademicInfoDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateAcademicInfoCommandHandler {
    private final AcademicInfoRepository repository;
    private final AcademicInfoDomainService domainService;
    private final AppUserRepository appUserRepository; // 2. Inyección del repositorio de usuario


    public Long handle(CreateAcademicInfoCommand cmd) {

        domainService.validateAcademicInfoUniqueness(cmd.getAppUserId(), cmd.getDegree(),cmd.getInstitutionName());

        AppUser appUser = appUserRepository.findById(cmd.getAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("AppUser not found with ID: " + cmd.getAppUserId()));

        AcademicInfo add = AcademicInfo.create(appUser,
                cmd.getInstitutionName(),
                cmd.getDegree(),
                cmd.getFieldOfStudy(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCompleted(),
                cmd.getDescription(),
                cmd.getGrade()
        );

        repository.save(add);

        return add.getId();
    }
}