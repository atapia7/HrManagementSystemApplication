package com.upc.hrsystem.application.JobCategory.Query;


import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetJobCategoryQueryHandler {
    private final JobCategoryRepository jobCategoryRepository;

    public Optional<JobCategory> findById(Long id){
        return jobCategoryRepository.findById(id);
    }
    public List<JobCategory> findAll(){
        return jobCategoryRepository.findAll();
    }
}
