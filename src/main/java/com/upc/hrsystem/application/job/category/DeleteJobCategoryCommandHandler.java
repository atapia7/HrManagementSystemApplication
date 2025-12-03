package com.upc.hrsystem.application.job.category;

import com.upc.hrsystem.application.job.category.Command.DeleteJobCategoryCommand;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteJobCategoryCommandHandler {
    private final JobCategoryRepository repository;

    public void handle(DeleteJobCategoryCommand cmd) {
        if (!repository.findById(cmd.getCategoryId()).isPresent()) {
            throw new IllegalArgumentException("Category not found with id: " + cmd.getCategoryId());
        }

        repository.deleteById(cmd.getCategoryId());
    }
}
