package com.upc.hrsystem.application.work.experience;

import com.upc.hrsystem.application.work.experience.Command.CreateWorkExperienceCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateWorkExperienceCommandHandler {
    private final WorkExperienceRepository repository;
    private final AppUserRepository userRepository;

    public Long handle(CreateWorkExperienceCommand cmd) {
        AppUser user = userRepository.findById(cmd.getAppUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getAppUserId()));

        WorkExperience experience = WorkExperience.create(
                user,
                cmd.getCompanyName(),
                cmd.getPosition(),
                cmd.getEmploymentType(),
                cmd.getIndustryType(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCurrentJob() != null ? cmd.getIsCurrentJob() : false,
                cmd.getResponsibilities(),
                cmd.getAchievements(),
                cmd.getLocation()
        );

        repository.save(experience);

        return experience.getId();
    }
}
