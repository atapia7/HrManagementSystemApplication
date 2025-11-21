package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.enums.SkillCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaSkillRepository extends JpaRepository<Skill, Long> {
    
    Optional<Skill> findByName(String name);
    
    List<Skill> findByCategory(SkillCategory category);
    
    List<Skill> findByIsActive(boolean isActive);
    
    boolean existsByName(String name);
    
    @Query("SELECT s FROM Skill s WHERE s.isActive = true ORDER BY s.name")
    List<Skill> findAllActiveSkills();
}
