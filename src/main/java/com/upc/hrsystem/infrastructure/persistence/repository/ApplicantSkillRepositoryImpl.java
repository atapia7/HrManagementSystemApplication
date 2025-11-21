package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import com.upc.hrsystem.infrastructure.persistence.jpa.JpaApplicantSkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ApplicantSkillRepositoryImpl implements ApplicantSkillRepository {

    private final JpaApplicantSkillRepository jpaRepository;

    @Override
    public ApplicantSkill save(ApplicantSkill applicantSkill) {
        return jpaRepository.save(applicantSkill);
    }

    @Override
    public Optional<ApplicantSkill> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<ApplicantSkill> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public List<ApplicantSkill> findByAppUserId(Long appUserId) {
        return jpaRepository.findByAppUserIdWithRelations(appUserId);
    }

    @Override
    public List<ApplicantSkill> findBySkillId(Long skillId) {
        return jpaRepository.findBySkillId(skillId);
    }

    @Override
    public List<ApplicantSkill> findByAppUserIdAndProficiencyLevel(Long appUserId, ProficiencyLevel level) {
        return jpaRepository.findByAppUserIdAndProficiencyLevel(appUserId, level);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByAppUserIdAndSkillId(Long appUserId, Long skillId) {
        return jpaRepository.existsByAppUserIdAndSkillId(appUserId, skillId);
    }
}
