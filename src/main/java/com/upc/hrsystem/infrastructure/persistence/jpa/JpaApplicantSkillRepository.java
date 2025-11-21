package com.upc.hrsystem.infrastructure.persistence.jpa;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaApplicantSkillRepository extends JpaRepository<ApplicantSkill, Long> {
    
    @Query("SELECT DISTINCT aps FROM ApplicantSkill aps " +
            "LEFT JOIN FETCH aps.appUser " +
            "LEFT JOIN FETCH aps.skill " +
            "WHERE aps.appUser.id = :appUserId")
    List<ApplicantSkill> findByAppUserIdWithRelations(@Param("appUserId") Long appUserId);
    
    List<ApplicantSkill> findByAppUserId(Long appUserId);
    
    List<ApplicantSkill> findBySkillId(Long skillId);
    
    @Query("SELECT aps FROM ApplicantSkill aps " +
            "WHERE aps.appUser.id = :appUserId AND aps.proficiencyLevel = :level")
    List<ApplicantSkill> findByAppUserIdAndProficiencyLevel(
            @Param("appUserId") Long appUserId, 
            @Param("level") ProficiencyLevel level);
    
    boolean existsByAppUserIdAndSkillId(Long appUserId, Long skillId);
}
