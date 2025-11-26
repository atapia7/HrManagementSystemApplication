package com.upc.hrsystem.infrastructure.persistence.repository;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.enums.ProficiencyLevel;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill.ApplicantSkillFilter;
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
    public List<ApplicantSkill> findAll(ApplicantSkillFilter filter) {
        return jpaRepository.findAllFiltered(filter);
    }

    @Override
    public List<ApplicantSkill> findByApplicantId(Long applicantId) {
        return jpaRepository.findByApplicantId(applicantId);
    }

    @Override
    public List<ApplicantSkill> findBySkillId(Long skillId) {
        return jpaRepository.findBySkillId(skillId);
    }

    @Override
    public List<ApplicantSkill> findByProficiencyLevel(String proficiencyLevel) {
        return jpaRepository.findByProficiencyLevel(ProficiencyLevel.valueOf(proficiencyLevel));
    }

    @Override
    public List<ApplicantSkill> findByIsVerified(Boolean isVerified) {
        return jpaRepository.findByIsVerified(isVerified);
    }

    @Override
    public List<ApplicantSkill> findByIsFeatured(Boolean isFeatured) {
        return jpaRepository.findByIsFeatured(isFeatured);
    }

    @Override
    public List<ApplicantSkill> findByApplicantIdAndProficiencyLevel(Long applicantId, ProficiencyLevel level) {
        return jpaRepository.findByApplicantIdAndProficiencyLevel(applicantId, level);
    }

    @Override
    public List<ApplicantSkill> findAllActiveSkills() {
        return jpaRepository.findAllActiveSkills();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public boolean existsByApplicantIdAndSkillId(Long applicantId, Long skillId) {
        return jpaRepository.existsByApplicantIdAndSkillId(applicantId, skillId);
    }
}
