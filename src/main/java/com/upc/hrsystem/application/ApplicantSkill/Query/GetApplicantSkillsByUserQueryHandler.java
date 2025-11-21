package com.upc.hrsystem.application.ApplicantSkill.Query;

import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.domain.repository.ApplicantSkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetApplicantSkillsByUserQueryHandler {
    
    private final ApplicantSkillRepository applicantSkillRepository;
    
    @Transactional(readOnly = true)
    public List<ApplicantSkill> handle(GetApplicantSkillsByUserQuery query) {
        return applicantSkillRepository.findByAppUserId(query.getAppUserId());
    }
}
