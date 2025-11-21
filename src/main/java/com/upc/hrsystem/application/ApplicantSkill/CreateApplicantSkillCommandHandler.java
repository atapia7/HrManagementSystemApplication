package com.upc.hrsystem.application.ApplicantSkill;

import com.upc.hrsystem.application.ApplicantSkill.Command.CreateApplicantSkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateApplicantSkillCommandHandler {
    
    private final ApplicantSkillRepository applicantSkillRepository;
    private final AppUserRepository appUserRepository;
    private final SkillRepository skillRepository;
    
    @Transactional
    public ApplicantSkill handle(CreateApplicantSkillCommand command) {
        // Verificar que el usuario existe
        AppUser appUser = appUserRepository.findById(command.getAppUserId())
            .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + command.getAppUserId()));
        
        // Verificar que la habilidad existe
        Skill skill = skillRepository.findById(command.getSkillId())
            .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + command.getSkillId()));
        
        // Verificar que el usuario no tenga ya esta habilidad
        if (applicantSkillRepository.existsByAppUserIdAndSkillId(command.getAppUserId(), command.getSkillId())) {
            throw new IllegalArgumentException("User already has this skill");
        }
        
        // Crear nueva relación
        ApplicantSkill applicantSkill = ApplicantSkill.create(
            appUser,
            skill,
            command.getProficiencyLevel(),
            command.getYearsOfExperience(),
            command.getNotes()
        );
        
        return applicantSkillRepository.save(applicantSkill);
    }
}
