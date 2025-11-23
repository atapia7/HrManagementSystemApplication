package com.upc.hrsystem.application.ApplicantSkill.Query;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill.ApplicantSkillFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetApplicantSkillQueryHandler {

    private final ApplicantSkillRepository applicantSkillRepository;

    public Optional<ApplicantSkill> findById(Long id) {
        return applicantSkillRepository.findById(id);
    }

    public List<ApplicantSkill> findByApplicantId(Long applicantId) {
        return applicantSkillRepository.findByApplicantId(applicantId);
    }

    public List<ApplicantSkill> findBySkillId(Long skillId) {
        return applicantSkillRepository.findBySkillId(skillId);
    }

    public List<ApplicantSkill> findByProficiencyLevel(String proficiencyLevel) {
        return applicantSkillRepository.findByProficiencyLevel(proficiencyLevel);
    }

    public List<ApplicantSkill> findByIsVerified(Boolean isVerified) {
        return applicantSkillRepository.findByIsVerified(isVerified);
    }

    public List<ApplicantSkill> findByIsFeatured(Boolean isFeatured) {
        return applicantSkillRepository.findByIsFeatured(isFeatured);
    }

    public List<ApplicantSkill> findAll(ApplicantSkillFilter filter) {
        return applicantSkillRepository.findAll(filter);
    }
}
