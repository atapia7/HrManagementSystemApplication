package com.upc.hrsystem.application.WorkExperience;

import com.upc.hrsystem.application.WorkExperience.Command.UpdateWorkExperienceCommand;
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
        WorkExperience workExperience = repository.findById(cmd.getWorkExperienceId())
                .orElseThrow(() -> new IllegalArgumentException("WorkExperience not found"));

        workExperience.update(
                cmd.getCompanyName(),
                cmd.getPosition(),
                cmd.getStartDate(),
                cmd.getEndDate(),
                cmd.getIsCurrentJob(),
                cmd.getDescription(),
                cmd.getLocation()
        );

        repository.save(workExperience);
    }
}

