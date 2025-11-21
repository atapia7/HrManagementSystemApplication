package com.upc.hrsystem.application.Skill.Query;

import com.upc.hrsystem.domain.entity.Skill;
import com.upc.hrsystem.domain.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetSkillQueryHandler {
    
    private final SkillRepository skillRepository;
    
    @Transactional(readOnly = true)
    public Skill handle(GetSkillQuery query) {
        return skillRepository.findById(query.getId())
            .orElseThrow(() -> new IllegalArgumentException("Skill not found with id: " + query.getId()));
    }
}
