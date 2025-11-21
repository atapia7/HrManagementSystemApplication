package com.upc.hrsystem.application.WorkExperience;

import com.upc.hrsystem.application.WorkExperience.Command.DeleteWorkExperienceCommand;
import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteWorkExperienceCommandHandler {
    private final WorkExperienceRepository repository;

    public void handle(DeleteWorkExperienceCommand cmd) {
        WorkExperience workExperience = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("WorkExperience not found"));

        repository.deleteById(cmd.getId());
    }
}

