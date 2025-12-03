package com.upc.hrsystem.application.JobCategory;

import com.upc.hrsystem.application.JobCategory.Command.UpdateJobCategoryCommand;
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

        if (cmd.getName() != null) {
            if (!category.getName().equals(cmd.getName())) {
                boolean exists = repository.existsByName(cmd.getName());
                if (exists) {
                    throw new IllegalArgumentException("Category with name '" + cmd.getName() + "' already exists");
                }
                category.setName(cmd.getName());
            }
            ;
            if (cmd.getDescription() != null) {
                category.setDescription(cmd.getDescription());
            }

            if (cmd.getActive() != null) {
                if (cmd.getActive()) {
                    category.activate();
                } else {
                    category.desactivate();
                }
            }
            repository.save(category);
        }
    }
}
