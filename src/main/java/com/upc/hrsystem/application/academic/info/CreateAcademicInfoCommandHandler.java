package com.upc.hrsystem.application.academic.info;

import com.upc.hrsystem.application.academic.info.Command.CreateAcademicInfoCommand;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateAcademicInfoCommandHandler {
    private final AcademicInfoRepository repository;
    private final AppUserRepository userRepository;

    public Long handle(CreateAcademicInfoCommand cmd) {
        // Buscar el usuario
        AppUser user = userRepository.findById(cmd.getAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getAppUserId()));

        // Validar que no exista información académica duplicada
        if (repository.existsByAppUserIdAndDegree(cmd.getAppUserId(), cmd.getDegree())) {
            throw new IllegalArgumentException("Academic info with degree '" + cmd.getDegree() + "' already exists for this user");
        }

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
