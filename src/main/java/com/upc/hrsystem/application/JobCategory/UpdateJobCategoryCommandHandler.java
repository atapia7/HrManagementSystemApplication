package com.upc.hrsystem.application.JobCategory;


import com.upc.hrsystem.application.JobCategory.Command.UpdateJobCategoryCommand;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import com.upc.hrsystem.domain.service.JobCategoryDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateJobCategoryCommandHandler {
    private final JobCategoryRepository repository;
    private final JobCategoryDomainService domainService;

    public void handle(UpdateJobCategoryCommand command) {

         JobCategory jcategory = repository.findById(command.getId())
                 .orElseThrow(()->new IllegalArgumentException("JobCategory not found with ID:"+ command.getId()));

         if(jcategory.getName().equalsIgnoreCase(command.getName())){
             domainService.validateName(command.getName());
         }

         jcategory.update(command.getName());

         repository.save(jcategory);
    }
}
