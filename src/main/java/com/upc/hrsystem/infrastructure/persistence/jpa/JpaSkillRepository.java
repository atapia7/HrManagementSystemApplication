package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.enums.SkillCategory;
import com.upc.hrsystem.infrastructure.DTOs.Skill.SkillFilter;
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
    
    List<Skill> findByActive(boolean active);
    
    boolean existsByName(String name);
    
    @Query("SELECT s FROM Skill s WHERE s.active = true ORDER BY s.name")
    List<Skill> findAllActiveSkills();

    @Query("SELECT DISTINCT s FROM Skill s " +
            "LEFT JOIN FETCH s.relatedJobCategory " +
            "WHERE (:#{#filter.name} IS NULL OR LOWER(s.name) LIKE LOWER(CONCAT('%', :#{#filter.name}, '%'))) AND " +
            "(:#{#filter.category} IS NULL OR s.category = :#{#filter.category}) AND " +
            "(:#{#filter.active} IS NULL OR s.active = :#{#filter.active}) AND " +
            "(:#{#filter.relatedJobCategoryId} IS NULL OR s.relatedJobCategory.id = :#{#filter.relatedJobCategoryId})")
    List<Skill> findAllFiltered(@Param("filter") SkillFilter filter);
}
