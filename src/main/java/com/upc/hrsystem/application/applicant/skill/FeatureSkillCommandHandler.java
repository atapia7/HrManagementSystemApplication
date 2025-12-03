package com.upc.hrsystem.application.applicant.skill;

import com.upc.hrsystem.application.applicant.skill.Command.FeatureSkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeatureSkillCommandHandler {

    private final ApplicantSkillRepository applicantSkillRepository;

    @Transactional
    public ApplicantSkill handle(FeatureSkillCommand command) {
        ApplicantSkill applicantSkill = applicantSkillRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "ApplicantSkill with id " + command.getId() + " not found"));

        applicantSkill.feature();

        return applicantSkillRepository.save(applicantSkill);
    }
}
