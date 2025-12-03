package com.upc.hrsystem.application.work.experience;

import com.upc.hrsystem.application.work.experience.Command.UpdateWorkExperienceCommand;
import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateWorkExperienceCommandHandler {
    private final WorkExperienceRepository repository;

    public void handle(UpdateWorkExperienceCommand cmd) {
        WorkExperience experience = repository.findById(cmd.getWorkExperienceId())
                .orElseThrow(() -> new IllegalArgumentException("Work experience not found with id: " + cmd.getWorkExperienceId()));

        experience.update(
                cmd.getCompanyName(),
                cmd.getPosition(),
                cmd.getEmploymentType(),
                cmd.getIndustryType(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCurrentJob() != null ? cmd.getIsCurrentJob() : experience.isCurrentJob(),
                cmd.getResponsibilities(),
                cmd.getAchievements(),
                cmd.getLocation()
        );

        repository.save(experience);
    }
}
