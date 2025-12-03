package com.upc.hrsystem.application.applicant.skill;

import com.upc.hrsystem.application.applicant.skill.Command.UpdateApplicantSkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateApplicantSkillCommandHandler {

    private final ApplicantSkillRepository applicantSkillRepository;

    @Transactional
    public ApplicantSkill handle(UpdateApplicantSkillCommand command) {
        ApplicantSkill applicantSkill = applicantSkillRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "ApplicantSkill with id " + command.getId() + " not found"));

        // Actualizar nivel de proficiencia y años de experiencia
        applicantSkill.updateProficiency(
                command.getProficiencyLevel(),
                command.getYearsOfExperience()
        );

        // Actualizar notas si se proporcionan
        if (command.getNotes() != null) {
            applicantSkill.updateNotes(command.getNotes());
        }

        return applicantSkillRepository.save(applicantSkill);
    }
}
