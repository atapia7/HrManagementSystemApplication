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
    public List<ApplicantSkill> findByApplicantId(Long applicantId) {
        return jpaRepository.findByApplicantIdWithRelations(applicantId);
    }

    @Override
    public List<ApplicantSkill> findBySkillId(Long skillId) {
        return jpaRepository.findBySkillId(skillId);
    }

    @Override
    public List<ApplicantSkill> findByApplicantIdAndProficiencyLevel(Long applicantId, ProficiencyLevel level) {
        return jpaRepository.findByApplicantIdAndProficiencyLevel(applicantId, level);
    }

    @Override
    public List<ApplicantSkill> findAllActiveSkills() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByApplicantIdAndSkillId(Long applicantId, Long skillId) {
        return jpaRepository.existsByApplicantIdAndSkillId(applicantId, skillId);
    }
}
