package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;

import java.util.List;
import java.util.Optional;

public interface ApplicantSkillRepository {
    ApplicantSkill save(ApplicantSkill applicantSkill);
    Optional<ApplicantSkill> findById(Long id);
    List<ApplicantSkill> findAll();
    List<ApplicantSkill> findByApplicantId(Long applicantId);
    List<ApplicantSkill> findBySkillId(Long skillId);
    List<ApplicantSkill> findByApplicantIdAndProficiencyLevel(Long applicantId, ProficiencyLevel level);

    List<ApplicantSkill> findAllActiveSkills();

    void deleteById(Long id);
    boolean existsByApplicantIdAndSkillId(Long applicantId, Long skillId);
}
