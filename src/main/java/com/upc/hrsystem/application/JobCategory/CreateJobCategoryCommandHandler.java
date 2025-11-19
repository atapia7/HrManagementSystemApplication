package com.upc.hrsystem.application.JobCategory;


import com.upc.hrsystem.application.JobCategory.Command.CreateJobCategoryCommand;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import com.upc.hrsystem.domain.service.JobCategoryDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateJobCategoryCommandHandler {
    private final JobCategoryRepository repository;
    private final JobCategoryDomainService domainService;

    public Long handle(CreateJobCategoryCommand command) {
        domainService.validateName(command.getName());
        JobCategory jobCategory = JobCategory.create(command.getName());
        repository.save(jobCategory);
        return jobCategory.getId();
    }
}
