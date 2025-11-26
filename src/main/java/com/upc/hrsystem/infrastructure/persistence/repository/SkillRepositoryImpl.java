package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.enums.SkillCategory;
import com.upc.hrsystem.domain.repository.SkillRepository;
import com.upc.hrsystem.infrastructure.DTOs.Skill.SkillFilter;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaSkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SkillRepositoryImpl implements SkillRepository {

    private final JpaSkillRepository jpaRepository;

    @Override
    public Skill save(Skill skill) {
        return jpaRepository.save(skill);
    }

    @Override
    public Optional<Skill> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<Skill> findByName(String name) {
        return jpaRepository.findByName(name);
    }

    @Override
    public List<Skill> findAll(SkillFilter filter) {
        return jpaRepository.findAllFiltered(filter);
    }

    @Override
    public List<Skill> findByCategory(SkillCategory category) {
        return jpaRepository.findByCategory(category);
    }

    @Override
    public List<Skill> findByIsActive(boolean isActive) {
        return jpaRepository.findByIsActive(isActive);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByName(name);
    }
}
