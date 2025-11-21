package com.upc.hrsystem.application.Skill;

import com.upc.hrsystem.application.Skill.Command.CreateSkillCommand;
import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateSkillCommandHandler {
    
    private final SkillRepository skillRepository;
    
    @Transactional
    public Skill handle(CreateSkillCommand command) {
        // Validar que no exista una habilidad con el mismo nombre
        if (skillRepository.existsByName(command.getName())) {
            throw new IllegalArgumentException("Skill with name '" + command.getName() + "' already exists");
        }
        
        // Crear nueva habilidad
        Skill skill = Skill.create(
            command.getName(),
            command.getDescription(),
            command.getCategory()
        );
        
        // Guardar y retornar
        return skillRepository.save(skill);
    }
}
