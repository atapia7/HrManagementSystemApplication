package com.upc.hrsystem.application.AcademicInfo;

import com.upc.hrsystem.application.AcademicInfo.Command.CreateAcademicInfoCommand;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.validator.AcademicInfoValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateAcademicInfoCommandHandler {
    private final AcademicInfoRepository repository;
    private final AppUserRepository userRepository;
    private final AcademicInfoValidator validator;

    public Long handle(CreateAcademicInfoCommand cmd) {
        // Validar reglas de negocio (ya valida existencia de usuario y unicidad de título)
        validator.validateUniqueDegreePerInstitution(cmd.getAppUserId(), cmd.getDegree(), cmd.getInstitutionName());
        
        // Obtener el usuario (ya validado por el validator)
        AppUser user = userRepository.findById(cmd.getAppUserId()).get();

        AcademicInfo academicInfo = AcademicInfo.create(
                user,
                cmd.getInstitutionName(),
                cmd.getDegree(),
                cmd.getFieldOfStudy(),
                cmd.getEducationLevel(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCurrentlyEnrolled() != null ? cmd.getIsCurrentlyEnrolled() : false,
                cmd.getDescription(),
                cmd.getAchievements(),
                cmd.getGrade()
        );

        repository.save(academicInfo);

        return academicInfo.getId();
    }
}
