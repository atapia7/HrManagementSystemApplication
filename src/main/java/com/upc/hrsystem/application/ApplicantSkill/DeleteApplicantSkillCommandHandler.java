package com.upc.hrsystem.application.ApplicantSkill;

import com.upc.hrsystem.application.ApplicantSkill.Command.DeleteApplicantSkillCommand;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteApplicantSkillCommandHandler {
    
    private final ApplicantSkillRepository applicantSkillRepository;
    
    @Transactional
    public void handle(DeleteApplicantSkillCommand command) {
        if (!applicantSkillRepository.findById(command.getId()).isPresent()) {
            throw new IllegalArgumentException("ApplicantSkill not found with id: " + command.getId());
        }
        
        applicantSkillRepository.deleteById(command.getId());
    }
}
