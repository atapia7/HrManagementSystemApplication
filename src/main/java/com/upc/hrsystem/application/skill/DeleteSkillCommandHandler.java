package com.upc.hrsystem.application.skill;

import com.upc.hrsystem.application.skill.Command.DeleteSkillCommand;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteSkillCommandHandler {
    private final SkillRepository repository;

    public void handle(DeleteSkillCommand cmd) {
        if (!repository.findById(cmd.getSkillId()).isPresent()) {
            throw new IllegalArgumentException("Skill not found with id: " + cmd.getSkillId());
        }

        repository.deleteById(cmd.getSkillId());
    }
}
