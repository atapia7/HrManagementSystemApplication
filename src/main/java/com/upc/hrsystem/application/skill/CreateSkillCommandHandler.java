package com.upc.hrsystem.application.skill;

import com.upc.hrsystem.application.skill.Command.CreateSkillCommand;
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
public class CreateSkillCommandHandler {
    private final SkillRepository repository;
    private final JobCategoryRepository jobCategoryRepository;

    public Long handle(CreateSkillCommand cmd) {
        // Validar que el nombre no exista
        if (repository.existsByName(cmd.getName())) {
            throw new IllegalArgumentException("Skill with name '" + cmd.getName() + "' already exists");
        }

        // Buscar JobCategory si se proporciona
        JobCategory relatedJobCategory = null;
        if (cmd.getRelatedJobCategoryId() != null) {
            relatedJobCategory = jobCategoryRepository.findById(cmd.getRelatedJobCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Job category not found with id: " + cmd.getRelatedJobCategoryId()));
        }

        Skill skill = Skill.create(
                cmd.getName(),
                cmd.getDescription(),
                cmd.getCategory(),
                relatedJobCategory
        );

        repository.save(skill);

        return skill.getId();
    }
}
