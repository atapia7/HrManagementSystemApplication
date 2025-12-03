package com.upc.hrsystem.application.job.category.Query;

import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import com.upc.hrsystem.web.dto.job.category.JobCategoryFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetJobCategoryQueryHandler {
    private final JobCategoryRepository repository;

    @Transactional(readOnly = true)
    public Optional<JobCategory> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<JobCategory> findAll(JobCategoryFilter filter) {

        if(filter.getName().equals("string")){
            filter.setName("");
        }
        return repository.findAll(filter);
    }


}
