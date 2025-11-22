package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.JobPosting.*;
import com.upc.hrsystem.application.JobPosting.Command.*;
import com.upc.hrsystem.application.JobPosting.Query.GetJobPostingQueryHandler;
import com.upc.hrsystem.domain.enums.JobPostingStatus;
import com.upc.hrsystem.infrastructure.DTOs.JobPosting.*;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/job-postings")
@RequiredArgsConstructor
@Validated
public class JobPostingController {
    private final CreateJobPostingCommandHandler createHandler;
    private final UpdateJobPostingCommandHandler updateHandler;
    private final DeleteJobPostingCommandHandler deleteHandler;
    private final PublishJobPostingCommandHandler publishHandler;
    private final CloseJobPostingCommandHandler closeHandler;
    private final PauseJobPostingCommandHandler pauseHandler;
    private final ReactivateJobPostingCommandHandler reactivateHandler;
    private final AddSkillCommandHandler addSkillHandler;
    private final RemoveSkillCommandHandler removeSkillHandler;
    private final GetJobPostingQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateJobPostingRequest request) {
        CreateJobPostingCommand command = CreateJobPostingCommand.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .requirements(request.getRequirements())
                .responsibilities(request.getResponsibilities())
                .benefits(request.getBenefits())
                .categoryId(request.getCategoryId())
                .locationId(request.getLocationId())
                .employmentType(request.getEmploymentType())
                .experienceLevel(request.getExperienceLevel())
                .minimumEducation(request.getMinimumEducation())
                .salaryMin(request.getSalaryMin())
                .salaryMax(request.getSalaryMax())
                .salaryPeriod(request.getSalaryPeriod())
                .vacancies(request.getVacancies())
                .applicationDeadline(request.getApplicationDeadline())
                .recruiterId(request.getRecruiterId())
                .companyId(request.getCompanyId())
                .hiringTeamId(request.getHiringTeamId())
                .build();

        Long jobPostingId = createHandler.handle(command);

        return ApiResponse.created(jobPostingId, "Job posting created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateJobPostingRequest request) {
        UpdateJobPostingCommand command = UpdateJobPostingCommand.builder()
                .jobPostingId(id)
                .title(request.getTitle())
                .description(request.getDescription())
                .requirements(request.getRequirements())
                .responsibilities(request.getResponsibilities())
                .benefits(request.getBenefits())
                .categoryId(request.getCategoryId())
                .locationId(request.getLocationId())
                .employmentType(request.getEmploymentType())
                .experienceLevel(request.getExperienceLevel())
                .minimumEducation(request.getMinimumEducation())
                .salaryMin(request.getSalaryMin())
                .salaryMax(request.getSalaryMax())
                .salaryPeriod(request.getSalaryPeriod())
                .vacancies(request.getVacancies())
                .applicationDeadline(request.getApplicationDeadline())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JobPostingResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(JobPostingResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Job posting with id " + id + " not found"));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<JobPostingResponse>>> getByStatus(@PathVariable JobPostingStatus status) {
        List<JobPostingResponse> jobPostings = queryHandler.findByStatus(status)
                .stream()
                .map(JobPostingResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(jobPostings);
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<ApiResponse<List<JobPostingResponse>>> getByRecruiter(@PathVariable Long recruiterId) {
        List<JobPostingResponse> jobPostings = queryHandler.findByRecruiterId(recruiterId)
                .stream()
                .map(JobPostingResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(jobPostings);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<JobPostingResponse>>> getByCategory(@PathVariable Long categoryId) {
        List<JobPostingResponse> jobPostings = queryHandler.findByCategoryId(categoryId)
                .stream()
                .map(JobPostingResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(jobPostings);
    }

    @GetMapping("/location/{locationId}")
    public ResponseEntity<ApiResponse<List<JobPostingResponse>>> getByLocation(@PathVariable Long locationId) {
        List<JobPostingResponse> jobPostings = queryHandler.findByLocationId(locationId)
                .stream()
                .map(JobPostingResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(jobPostings);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<JobPostingResponse>>> getAll(@ModelAttribute JobPostingFilter filter) {
        List<JobPostingResponse> jobPostings = queryHandler.findAll(filter)
                .stream()
                .map(JobPostingResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(jobPostings);
    }

    // Lifecycle management endpoints
    @PostMapping("/{id}/publish")
    public ResponseEntity<ApiResponse<Void>> publish(@PathVariable Long id) {
        PublishJobPostingCommand command = new PublishJobPostingCommand(id);
        publishHandler.handle(command);
        return ApiResponse.ok("Job posting published successfully");
    }

    @PostMapping("/{id}/close")
    public ResponseEntity<ApiResponse<Void>> close(@PathVariable Long id) {
        CloseJobPostingCommand command = new CloseJobPostingCommand(id);
        closeHandler.handle(command);
        return ApiResponse.ok("Job posting closed successfully");
    }

    @PostMapping("/{id}/pause")
    public ResponseEntity<ApiResponse<Void>> pause(@PathVariable Long id) {
        PauseJobPostingCommand command = new PauseJobPostingCommand(id);
        pauseHandler.handle(command);
        return ApiResponse.ok("Job posting paused successfully");
    }

    @PostMapping("/{id}/reactivate")
    public ResponseEntity<ApiResponse<Void>> reactivate(@PathVariable Long id) {
        ReactivateJobPostingCommand command = new ReactivateJobPostingCommand(id);
        reactivateHandler.handle(command);
        return ApiResponse.ok("Job posting reactivated successfully");
    }

    // Skill management endpoints
    @PostMapping("/{id}/skills")
    public ResponseEntity<ApiResponse<Void>> addSkill(@PathVariable Long id, @Valid @RequestBody SkillRequest request) {
        AddSkillCommand command = new AddSkillCommand(id, request.getSkillId());
        addSkillHandler.handle(command);
        return ApiResponse.ok("Skill added successfully");
    }

    @DeleteMapping("/{id}/skills/{skillId}")
    public ResponseEntity<ApiResponse<Void>> removeSkill(@PathVariable Long id, @PathVariable Long skillId) {
        RemoveSkillCommand command = new RemoveSkillCommand(id, skillId);
        removeSkillHandler.handle(command);
        return ApiResponse.ok("Skill removed successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteJobPostingCommand command = new DeleteJobPostingCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
