package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.WorkExperience.Command.CreateWorkExperienceCommand;
import com.upc.hrsystem.application.WorkExperience.Command.DeleteWorkExperienceCommand;
import com.upc.hrsystem.application.WorkExperience.Command.UpdateWorkExperienceCommand;
import com.upc.hrsystem.application.WorkExperience.CreateWorkExperienceCommandHandler;
import com.upc.hrsystem.application.WorkExperience.DeleteWorkExperienceCommandHandler;
import com.upc.hrsystem.application.WorkExperience.Query.GetWorkExperienceQueryHandler;
import com.upc.hrsystem.application.WorkExperience.UpdateWorkExperienceCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.WorkExperience.CreateWorkExperienceRequest;
import com.upc.hrsystem.infrastructure.DTOs.WorkExperience.UpdateWorkExperienceRequest;
import com.upc.hrsystem.infrastructure.DTOs.WorkExperience.WorkExperienceResponse;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/work-experiences")
@RequiredArgsConstructor
@Validated
public class WorkExperienceController {
    private final CreateWorkExperienceCommandHandler createHandler;
    private final UpdateWorkExperienceCommandHandler updateHandler;
    private final DeleteWorkExperienceCommandHandler deleteHandler;
    private final GetWorkExperienceQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateWorkExperienceRequest request) {
        CreateWorkExperienceCommand command = CreateWorkExperienceCommand.builder()
                .appUserId(request.getAppUserId())
                .companyName(request.getCompanyName())
                .position(request.getPosition())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentJob(request.getIsCurrentJob())
                .description(request.getDescription())
                .location(request.getLocation())
                .build();

        Long workExperienceId = createHandler.handle(command);

        return ApiResponse.created(workExperienceId, "WorkExperience created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateWorkExperienceRequest request) {
        UpdateWorkExperienceCommand command = UpdateWorkExperienceCommand.builder()
                .workExperienceId(id)
                .companyName(request.getCompanyName())
                .position(request.getPosition())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentJob(request.getIsCurrentJob())
                .description(request.getDescription())
                .location(request.getLocation())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkExperienceResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(WorkExperienceResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("WorkExperience with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<WorkExperienceResponse>>> getAll() {
        List<WorkExperienceResponse> workExperiences = queryHandler.findAll()
                .stream()
                .map(WorkExperienceResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(workExperiences);
    }

    @GetMapping("/user/{appUserId}")
    public ResponseEntity<ApiResponse<List<WorkExperienceResponse>>> getByUser(@PathVariable Long appUserId) {
        List<WorkExperienceResponse> workExperiences = queryHandler.findByAppUserId(appUserId)
                .stream()
                .map(WorkExperienceResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(workExperiences);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteWorkExperienceCommand command = new DeleteWorkExperienceCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

