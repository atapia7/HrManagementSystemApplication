package com.upc.hrsystem.application.work.experience;

import com.upc.hrsystem.application.work.experience.Command.MarkAsEndedCommand;
import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class MarkAsEndedCommandHandler {
    private final WorkExperienceRepository repository;

    public void handle(MarkAsEndedCommand cmd) {
        WorkExperience experience = repository.findById(cmd.getWorkExperienceId())
                .orElseThrow(() -> new IllegalArgumentException("Work experience not found with id: " + cmd.getWorkExperienceId()));

        experience.markAsEnded(cmd.getEndDate());

        repository.save(experience);
    }
}
