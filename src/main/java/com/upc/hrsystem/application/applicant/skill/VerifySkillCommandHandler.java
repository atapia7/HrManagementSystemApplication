package com.upc.hrsystem.application.applicant.skill;

import com.upc.hrsystem.application.applicant.skill.Command.VerifySkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerifySkillCommandHandler {

    private final ApplicantSkillRepository applicantSkillRepository;

    @Transactional
    public ApplicantSkill handle(VerifySkillCommand command) {
        ApplicantSkill applicantSkill = applicantSkillRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "ApplicantSkill with id " + command.getId() + " not found"));

        applicantSkill.verify(command.getVerificationMethod());

        return applicantSkillRepository.save(applicantSkill);
    }
}
