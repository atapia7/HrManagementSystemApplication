package com.upc.hrsystem.application.applicant.skill;

import com.upc.hrsystem.application.applicant.skill.Command.DeleteApplicantSkillCommand;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteApplicantSkillCommandHandler {

    private final ApplicantSkillRepository applicantSkillRepository;

    @Transactional
    public void handle(DeleteApplicantSkillCommand command) {
        if (!applicantSkillRepository.existsById(command.getId())) {
            throw new IllegalArgumentException(
                    "ApplicantSkill with id " + command.getId() + " not found");
        }
        applicantSkillRepository.deleteById(command.getId());
    }
}
