package com.upc.hrsystem.application.Skill.Query;

import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.enums.SkillCategory;
import com.upc.hrsystem.domain.repository.SkillRepository;
import com.upc.hrsystem.infrastructure.DTOs.Skill.SkillFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetSkillQueryHandler {
    private final SkillRepository repository;

    @Transactional(readOnly = true)
    public Optional<Skill> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Skill> findByName(String name) {
        return repository.findByName(name);
    }

    @Transactional(readOnly = true)
    public List<Skill> findByCategory(SkillCategory category) {
        return repository.findByCategory(category);
    }

    @Transactional(readOnly = true)
    public List<Skill> findByIsActive(boolean isActive) {
        return repository.findByIsActive(isActive);
    }

    @Transactional(readOnly = true)
    public List<Skill> findAll(SkillFilter filter) {
        return repository.findAll(filter);
    }
}
