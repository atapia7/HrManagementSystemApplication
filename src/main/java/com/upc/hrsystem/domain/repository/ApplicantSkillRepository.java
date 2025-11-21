package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;

import java.util.List;
import java.util.Optional;

public interface ApplicantSkillRepository {
    ApplicantSkill save(ApplicantSkill applicantSkill);
    Optional<ApplicantSkill> findById(Long id);
    List<ApplicantSkill> findAll();
    List<ApplicantSkill> findByAppUserId(Long appUserId);
    List<ApplicantSkill> findBySkillId(Long skillId);
    List<ApplicantSkill> findByAppUserIdAndProficiencyLevel(Long appUserId, ProficiencyLevel level);
    void deleteById(Long id);
    boolean existsByAppUserIdAndSkillId(Long appUserId, Long skillId);
}
