package com.upc.hrsystem.application.Skill.Query;

import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListSkillsQueryHandler {
    
    private final SkillRepository skillRepository;
    
    @Transactional(readOnly = true)
    public List<Skill> handle(ListSkillsQuery query) {
        // Si se especifica categoría, filtrar por categoría
        if (query.getCategory() != null) {
            return skillRepository.findByCategory(query.getCategory());
        }
        
        // Si se especifica isActive, filtrar por estado activo
        if (query.getIsActive() != null) {
            return skillRepository.findByIsActive(query.getIsActive());
        }
        
        // Si no hay filtros, retornar todas
        return skillRepository.findAll();
    }
}
