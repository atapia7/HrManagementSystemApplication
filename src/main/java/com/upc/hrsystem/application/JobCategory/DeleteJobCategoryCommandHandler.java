package com.upc.hrsystem.application.JobCategory;

import com.upc.hrsystem.application.JobCategory.Command.DeleteJobCategoryCommand;
import com.upc.hrsystem.domain.entity.JobCategory;
import com.upc.hrsystem.domain.repository.JobCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteJobCategoryCommandHandler {
    private final JobCategoryRepository repository;

    public void handle(DeleteJobCategoryCommand command) {
        JobCategory jc = repository.findById(command.getId()).orElseThrow(() -> new IllegalArgumentException("Location not found"));;
        if (jc != null) {
            repository.deleteById(command.getId());
        }

    }
}