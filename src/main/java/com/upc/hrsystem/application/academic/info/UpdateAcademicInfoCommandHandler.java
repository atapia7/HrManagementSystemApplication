package com.upc.hrsystem.application.academic.info;

import com.upc.hrsystem.application.academic.info.Command.UpdateAcademicInfoCommand;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateAcademicInfoCommandHandler {
    private final AcademicInfoRepository repository;

    public void handle(UpdateAcademicInfoCommand cmd) {
        AcademicInfo academicInfo = repository.findById(cmd.getAcademicInfoId())
                .orElseThrow(() -> new IllegalArgumentException("Academic info not found with id: " + cmd.getAcademicInfoId()));

        academicInfo.update(
                cmd.getInstitutionName(),
                cmd.getDegree(),
                cmd.getFieldOfStudy(),
                cmd.getEducationLevel(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCurrentlyEnrolled() != null ? cmd.getIsCurrentlyEnrolled() : academicInfo.isCurrentlyEnrolled(),
                cmd.getDescription(),
                cmd.getAchievements(),
                cmd.getGrade()
        );

        repository.save(academicInfo);
    }
}
