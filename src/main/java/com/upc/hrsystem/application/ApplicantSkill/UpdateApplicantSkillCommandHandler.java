package com.upc.hrsystem.application.ApplicantSkill;

import com.upc.hrsystem.application.ApplicantSkill.Command.UpdateApplicantSkillCommand;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateApplicantSkillCommandHandler {
    
    private final ApplicantSkillRepository applicantSkillRepository;
    
    @Transactional
    public ApplicantSkill handle(UpdateApplicantSkillCommand command) {
        ApplicantSkill applicantSkill = applicantSkillRepository.findById(command.getId())
            .orElseThrow(() -> new IllegalArgumentException("ApplicantSkill not found with id: " + command.getId()));
        
        if (command.getProficiencyLevel() != null) {
            applicantSkill.updateProficiency(command.getProficiencyLevel(), command.getYearsOfExperience());
        }
        
        if (command.getNotes() != null) {
            applicantSkill.setNotes(command.getNotes());
        }
        
        return applicantSkillRepository.save(applicantSkill);
    }
}
