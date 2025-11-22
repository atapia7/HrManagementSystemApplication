package com.upc.hrsystem.application.Skill;

import com.upc.hrsystem.application.Skill.Command.DeactivateSkillCommand;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeactivateSkillCommandHandler {
    private final SkillRepository repository;

    public void handle(DeactivateSkillCommand cmd) {
        Skill skill = repository.findById(cmd.getSkillId())
                .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + cmd.getSkillId()));

        skill.deactivate();

        repository.save(skill);
    }
}
