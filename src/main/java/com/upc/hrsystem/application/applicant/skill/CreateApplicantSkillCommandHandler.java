package com.upc.hrsystem.application.applicant.skill;

import com.upc.hrsystem.application.applicant.skill.Command.CreateApplicantSkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.SkillRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateApplicantSkillCommandHandler {

    private final ApplicantSkillRepository applicantSkillRepository;
    private final AppUserRepository appUserRepository;
    private final SkillRepository skillRepository;

    @Transactional
    public ApplicantSkill handle(CreateApplicantSkillCommand command) {
        // Validar que exista el candidato
        AppUser applicant = appUserRepository.findById(command.getApplicantId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Applicant with id " + command.getApplicantId() + " not found"));

        // Validar que exista la habilidad
        Skill skill = skillRepository.findById(command.getSkillId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Skill with id " + command.getSkillId() + " not found"));

        // Validar que no exista ya esta combinación
        if (applicantSkillRepository.existsByApplicantIdAndSkillId(
                command.getApplicantId(), command.getSkillId())) {
            throw new IllegalArgumentException(
                    "Applicant already has this skill registered");
        }

        // Crear la habilidad del candidato usando el método factory
        ApplicantSkill applicantSkill = ApplicantSkill.create(
                applicant,
                skill,
                command.getProficiencyLevel(),
                command.getYearsOfExperience(),
                command.isVerified(),
                command.getVerificationMethod(),
                command.getNotes(),
                command.isFeatured()
        );

        return applicantSkillRepository.save(applicantSkill);
    }
}
