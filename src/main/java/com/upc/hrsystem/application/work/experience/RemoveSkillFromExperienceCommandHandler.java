package com.upc.hrsystem.application.work.experience;

import com.upc.hrsystem.application.work.experience.Command.RemoveSkillFromExperienceCommand;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.entity.WorkExperience;
import com.upc.hrsystem.domain.repository.SkillRepository;
import com.upc.hrsystem.domain.repository.WorkExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class RemoveSkillFromExperienceCommandHandler {
    private final WorkExperienceRepository repository;
    private final SkillRepository skillRepository;

    public void handle(RemoveSkillFromExperienceCommand cmd) {
        WorkExperience experience = repository.findById(cmd.getWorkExperienceId())
                .orElseThrow(() -> new IllegalArgumentException("Work experience not found with id: " + cmd.getWorkExperienceId()));

        Skill skill = skillRepository.findById(cmd.getSkillId())
                .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + cmd.getSkillId()));

        experience.removeSkill(skill);

        repository.save(experience);
    }
}
