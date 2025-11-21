package com.upc.hrsystem.application.Skill;

import com.upc.hrsystem.application.Skill.Command.DeleteSkillCommand;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteSkillCommandHandler {
    
    private final SkillRepository skillRepository;
    
    @Transactional
    public void handle(DeleteSkillCommand command) {
        // Verificar que la habilidad existe
        if (!skillRepository.findById(command.getId()).isPresent()) {
            throw new IllegalArgumentException("Skill not found with id: " + command.getId());
        }
        
        // Eliminar la habilidad
        skillRepository.deleteById(command.getId());
    }
}
