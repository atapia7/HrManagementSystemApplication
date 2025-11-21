package com.upc.hrsystem.application.Skill;

import com.upc.hrsystem.application.Skill.Command.UpdateSkillCommand;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateSkillCommandHandler {
    
    private final SkillRepository skillRepository;
    
    @Transactional
    public Skill handle(UpdateSkillCommand command) {
        // Buscar la habilidad
        Skill skill = skillRepository.findById(command.getId())
            .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + command.getId()));
        
        // Actualizar campos si están presentes
        if (command.getName() != null && !command.getName().trim().isEmpty()) {
            // Verificar que el nombre no esté en uso por otra habilidad
            skillRepository.findByName(command.getName())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(command.getId())) {
                        throw new IllegalArgumentException("Skill with name '" + command.getName() + "' already exists");
                    }
                });
            skill.setName(command.getName());
        }
        
        if (command.getDescription() != null) {
            skill.setDescription(command.getDescription());
        }
        
        if (command.getCategory() != null) {
            skill.setCategory(command.getCategory());
        }
        
        if (command.getIsActive() != null) {
            skill.setActive(command.getIsActive());
        }
        
        skill.updateTimestamp();
        
        // Guardar y retornar
        return skillRepository.save(skill);
    }
}
