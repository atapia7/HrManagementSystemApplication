package com.upc.hrsystem.application.applicant.skill;

import com.upc.hrsystem.application.applicant.skill.Command.UnverifySkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UnverifySkillCommandHandler {

    private final ApplicantSkillRepository applicantSkillRepository;

    @Transactional
    public ApplicantSkill handle(UnverifySkillCommand command) {
        ApplicantSkill applicantSkill = applicantSkillRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "ApplicantSkill with id " + command.getId() + " not found"));

        applicantSkill.unverify();

        return applicantSkillRepository.save(applicantSkill);
    }
}
