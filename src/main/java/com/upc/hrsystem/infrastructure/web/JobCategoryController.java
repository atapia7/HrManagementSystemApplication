package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.JobCategory.Command.CreateJobCategoryCommand;
import com.upc.hrsystem.application.JobCategory.Command.DeleteJobCategoryCommand;
import com.upc.hrsystem.application.JobCategory.Command.UpdateJobCategoryCommand;
import com.upc.hrsystem.application.JobCategory.CreateJobCategoryCommandHandler;
import com.upc.hrsystem.application.JobCategory.DeleteJobCategoryCommandHandler;
import com.upc.hrsystem.application.JobCategory.Query.GetJobCategoryQueryHandler;
import com.upc.hrsystem.application.JobCategory.UpdateJobCategoryCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.JobCategory.JobCategoryFilter;
import com.upc.hrsystem.infrastructure.DTOs.JobCategory.JobCategoryResponse;
import com.upc.hrsystem.infrastructure.DTOs.JobCategory.CreateJobCategoryRequest;
import com.upc.hrsystem.infrastructure.DTOs.JobCategory.UpdateJobCategoryRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/job-categories")
@RequiredArgsConstructor
@Validated
public class JobCategoryController {
    private final CreateJobCategoryCommandHandler createHandler;
    private final UpdateJobCategoryCommandHandler updateHandler;
    private final DeleteJobCategoryCommandHandler deleteHandler;
    private final GetJobCategoryQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateJobCategoryRequest request) {
        CreateJobCategoryCommand command = CreateJobCategoryCommand.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        Long categoryId = createHandler.handle(command);

        return ApiResponse.created(categoryId, "Job category created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateJobCategoryRequest request) {
        UpdateJobCategoryCommand command = UpdateJobCategoryCommand.builder()
                .categoryId(id)
                .name(request.getName())
                .description(request.getDescription())
                .isActive(request.getIsActive())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JobCategoryResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(JobCategoryResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Job category with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<JobCategoryResponse>>> getAll(@ModelAttribute JobCategoryFilter filter) {
        List<JobCategoryResponse> categories = queryHandler.findAll(filter)
                .stream()
                .map(JobCategoryResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(categories);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteJobCategoryCommand command = new DeleteJobCategoryCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
