package com.upc.hrsystem.application.work.experience;

import com.upc.hrsystem.application.work.experience.Command.AddSkillToExperienceCommand;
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
public class AddSkillToExperienceCommandHandler {
    private final WorkExperienceRepository repository;
    private final SkillRepository skillRepository;

    public void handle(AddSkillToExperienceCommand cmd) {
        WorkExperience experience = repository.findById(cmd.getWorkExperienceId())
                .orElseThrow(() -> new IllegalArgumentException("Work experience not found with id: " + cmd.getWorkExperienceId()));

        Skill skill = skillRepository.findById(cmd.getSkillId())
                .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + cmd.getSkillId()));

        experience.addSkill(skill);

        repository.save(experience);
    }
}
