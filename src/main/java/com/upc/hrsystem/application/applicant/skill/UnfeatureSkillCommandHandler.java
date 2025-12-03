package com.upc.hrsystem.application.applicant.skill;

import com.upc.hrsystem.application.applicant.skill.Command.UnfeatureSkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UnfeatureSkillCommandHandler {

    private final ApplicantSkillRepository applicantSkillRepository;

    @Transactional
    public ApplicantSkill handle(UnfeatureSkillCommand command) {
        ApplicantSkill applicantSkill = applicantSkillRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "ApplicantSkill with id " + command.getId() + " not found"));

        applicantSkill.unfeature();

        return applicantSkillRepository.save(applicantSkill);
    }
}
