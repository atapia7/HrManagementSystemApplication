package com.upc.hrsystem.application.job.category;

import com.upc.hrsystem.application.job.category.Command.UpdateJobCategoryCommand;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateJobCategoryCommandHandler {
    private final JobCategoryRepository repository;

    public void handle(UpdateJobCategoryCommand cmd) {
        JobCategory category = repository.findById(cmd.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + cmd.getCategoryId()));

        if (cmd.getName() != null && !cmd.getName().equals(category.getName())) {
          boolean exist=  repository.existsByName(cmd.getName());
                if (exist) {
                            throw new IllegalArgumentException("Category with name '" + cmd.getName() + "' already exists");
                        }
                    };

        category.setName(cmd.getName());
        category.setDescription(cmd.getDescription());
        if (cmd.getIsActive() != null) {
            if (cmd.getIsActive()) {
                category.activate();
            } else {
                category.deactivate();
            }
        }
        repository.save(category);
        }
}
