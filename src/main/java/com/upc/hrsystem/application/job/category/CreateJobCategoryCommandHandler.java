package com.upc.hrsystem.application.job.category;

import com.upc.hrsystem.application.job.category.Command.CreateJobCategoryCommand;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateJobCategoryCommandHandler {
    private final JobCategoryRepository repository;

    public Long handle(CreateJobCategoryCommand cmd) {
        // Validar que no exista una categoría con el mismo nombre
        if (repository.existsByName(cmd.getName())) {
            throw new IllegalArgumentException("Category with name '" + cmd.getName() + "' already exists");
        }

        JobCategory category = JobCategory.create(
                cmd.getName(),
                cmd.getDescription()
        );

        repository.save(category);

        return category.getId();
    }
}
