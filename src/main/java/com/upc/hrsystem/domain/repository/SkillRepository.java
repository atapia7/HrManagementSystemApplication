package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.enums.SkillCategory;
import com.upc.hrsystem.infrastructure.DTOs.Skill.SkillFilter;

import java.util.List;
import java.util.Optional;

public interface SkillRepository {
    Skill save(Skill skill);
    Optional<Skill> findById(Long id);
    Optional<Skill> findByName(String name);
    List<Skill> findAll(SkillFilter filter);
    List<Skill> findByCategory(SkillCategory category);
    List<Skill> findByIsActive(boolean isActive);
    void deleteById(Long id);
    boolean existsByName(String name);
}
