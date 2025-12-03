package com.upc.hrsystem.application.work.experience;

import com.upc.hrsystem.application.work.experience.Command.DeleteWorkExperienceCommand;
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
        if (!repository.findById(cmd.getWorkExperienceId()).isPresent()) {
            throw new IllegalArgumentException("Work experience not found with id: " + cmd.getWorkExperienceId());
        }

        repository.deleteById(cmd.getWorkExperienceId());
    }
}
