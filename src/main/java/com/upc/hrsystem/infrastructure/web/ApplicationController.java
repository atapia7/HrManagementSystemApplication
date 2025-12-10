package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Application.Command.CreateApplicationCommand;
import com.upc.hrsystem.application.Application.Command.DeleteApplicationCommand;
import com.upc.hrsystem.application.Application.Command.UpdateApplicationCommand;
import com.upc.hrsystem.application.Application.CreateApplicationCommandHandler;
import com.upc.hrsystem.application.Application.DeleteApplicationCommandHandler;
import com.upc.hrsystem.application.Application.Query.GetApplicationQueryHandler;
import com.upc.hrsystem.application.Application.UpdateApplicationCommandHandler;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.infrastructure.DTOs.Application.ApplicationFilter;
import com.upc.hrsystem.infrastructure.DTOs.Application.ApplicationResponse;
import com.upc.hrsystem.infrastructure.DTOs.Application.CreateApplicationRequest;
import com.upc.hrsystem.infrastructure.DTOs.Application.UpdateApplicationRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@Validated
public class ApplicationController {
    private final CreateApplicationCommandHandler createHandler;
    private final UpdateApplicationCommandHandler updateHandler;
    private final DeleteApplicationCommandHandler deleteHandler;
    private final GetApplicationQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateApplicationRequest request) {
        CreateApplicationCommand command = CreateApplicationCommand.builder()
                .jobPostingId(request.getJobPostingId())
                .appUserId(request.getAppUserId())
                .source(request.getSource())
                .coverLetter(request.getCoverLetter())
                .cvPath(request.getCvPath())
                .yearsOfExperience(request.getYearsOfExperience())
                .build();

        Long applicationId = createHandler.handle(command);

        return ApiResponse.created(applicationId, "Application created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateApplicationRequest request) {
        UpdateApplicationCommand command = UpdateApplicationCommand.builder()
                .applicationId(id)
                .status(request.getStatus())
                .reviewedById(request.getReviewedById())
                .notes(request.getNotes())
                .matchingScore(request.getMatchingScore())
                .currentStageId(request.getCurrentStageId())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(ApplicationResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Application with id " + id + " not found"));
    }

    @GetMapping("/job-posting/{jobPostingId}")
    public ResponseEntity<ApiResponse<List<ApplicationResponse>>> getByJobPosting(@PathVariable Long jobPostingId) {
        List<ApplicationResponse> applications = queryHandler.findByJobPostingId(jobPostingId)
                .stream()
                .map(ApplicationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(applications);
    }

    @GetMapping("/user/{userId}")
    @Transactional(readOnly = true)
    public ResponseEntity<ApiResponse<List<ApplicationResponse>>> getByUser(@PathVariable Long userId) {
        List<ApplicationResponse> applications = queryHandler.findByAppUserId(userId)
                .stream()
                .map(ApplicationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(applications);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<ApplicationResponse>>> getByStatus(@PathVariable ApplicationStatus status) {
        List<ApplicationResponse> applications = queryHandler.findByStatus(status)
                .stream()
                .map(ApplicationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(applications);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicationResponse>>> getAll(@ModelAttribute ApplicationFilter filter) {
        List<ApplicationResponse> applications = queryHandler.findAll(filter)
                .stream()
                .map(ApplicationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(applications);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteApplicationCommand command = new DeleteApplicationCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.ok(null);  // Devuelve 200 con {success: true, data: null}
    }
}
