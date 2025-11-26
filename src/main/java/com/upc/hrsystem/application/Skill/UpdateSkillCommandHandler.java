package com.upc.hrsystem.application.Skill;

import com.upc.hrsystem.application.Skill.Command.UpdateSkillCommand;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateSkillCommandHandler {
    private final SkillRepository repository;
    private final JobCategoryRepository jobCategoryRepository;

    public void handle(UpdateSkillCommand cmd) {
        Skill skill = repository.findById(cmd.getSkillId())
                .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + cmd.getSkillId()));

        // Validar nombre único si se está cambiando
        if (cmd.getName() != null && !cmd.getName().equals(skill.getName())) {
            if (repository.existsByName(cmd.getName())) {
                throw new IllegalArgumentException("Skill with name '" + cmd.getName() + "' already exists");
            }
        }

        // Buscar JobCategory si se proporciona
        JobCategory relatedJobCategory = null;
        if (cmd.getRelatedJobCategoryId() != null) {
            relatedJobCategory = jobCategoryRepository.findById(cmd.getRelatedJobCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Job category not found with id: " + cmd.getRelatedJobCategoryId()));
        }

        skill.update(
                cmd.getName(),
                cmd.getCategory(),
                cmd.getDescription(),
                relatedJobCategory
        );

        repository.save(skill);
    }
}
