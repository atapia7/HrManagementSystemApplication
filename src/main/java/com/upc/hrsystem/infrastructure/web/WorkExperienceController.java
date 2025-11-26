package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.WorkExperience.*;
import com.upc.hrsystem.application.WorkExperience.Command.*;
import com.upc.hrsystem.application.WorkExperience.Query.GetWorkExperienceQueryHandler;
import com.upc.hrsystem.infrastructure.DTOs.WorkExperience.*;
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
    private final MarkAsEndedCommandHandler markAsEndedHandler;
    private final AddSkillToExperienceCommandHandler addSkillHandler;
    private final RemoveSkillFromExperienceCommandHandler removeSkillHandler;
    private final GetWorkExperienceQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateWorkExperienceRequest request) {
        CreateWorkExperienceCommand command = CreateWorkExperienceCommand.builder()
                .appUserId(request.getAppUserId())
                .companyName(request.getCompanyName())
                .position(request.getPosition())
                .employmentType(request.getEmploymentType())
                .industryType(request.getIndustryType())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentJob(request.getIsCurrentJob())
                .responsibilities(request.getResponsibilities())
                .achievements(request.getAchievements())
                .location(request.getLocation())
                .build();

        Long workExperienceId = createHandler.handle(command);

        return ApiResponse.created(workExperienceId, "Work experience created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateWorkExperienceRequest request) {
        UpdateWorkExperienceCommand command = UpdateWorkExperienceCommand.builder()
                .workExperienceId(id)
                .companyName(request.getCompanyName())
                .position(request.getPosition())
                .employmentType(request.getEmploymentType())
                .industryType(request.getIndustryType())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentJob(request.getIsCurrentJob())
                .responsibilities(request.getResponsibilities())
                .achievements(request.getAchievements())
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
                .orElse(ApiResponse.notFound("Work experience with id " + id + " not found"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<WorkExperienceResponse>>> getByUser(@PathVariable Long userId) {
        List<WorkExperienceResponse> experiences = queryHandler.findByAppUserId(userId)
                .stream()
                .map(WorkExperienceResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(experiences);
    }

    @GetMapping("/current/{isCurrentJob}")
    public ResponseEntity<ApiResponse<List<WorkExperienceResponse>>> getByCurrentJob(@PathVariable Boolean isCurrentJob) {
        List<WorkExperienceResponse> experiences = queryHandler.findByIsCurrentJob(isCurrentJob)
                .stream()
                .map(WorkExperienceResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(experiences);
    }

    @GetMapping("/company/{companyName}")
    public ResponseEntity<ApiResponse<List<WorkExperienceResponse>>> getByCompany(@PathVariable String companyName) {
        List<WorkExperienceResponse> experiences = queryHandler.findByCompanyName(companyName)
                .stream()
                .map(WorkExperienceResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(experiences);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<WorkExperienceResponse>>> getAll(@ModelAttribute WorkExperienceFilter filter) {
        List<WorkExperienceResponse> experiences = queryHandler.findAll(filter)
                .stream()
                .map(WorkExperienceResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(experiences);
    }

    @PostMapping("/{id}/mark-as-ended")
    public ResponseEntity<ApiResponse<Void>> markAsEnded(@PathVariable Long id, @Valid @RequestBody(required = false) MarkAsEndedRequest request) {
        MarkAsEndedCommand command = new MarkAsEndedCommand(
                id,
                request != null ? request.getEndDate() : null
        );
        markAsEndedHandler.handle(command);
        return ApiResponse.ok("Work experience marked as ended successfully");
    }

    @PostMapping("/{id}/skills")
    public ResponseEntity<ApiResponse<Void>> addSkill(@PathVariable Long id, @Valid @RequestBody SkillRequest request) {
        AddSkillToExperienceCommand command = new AddSkillToExperienceCommand(id, request.getSkillId());
        addSkillHandler.handle(command);
        return ApiResponse.ok("Skill added successfully");
    }

    @DeleteMapping("/{id}/skills/{skillId}")
    public ResponseEntity<ApiResponse<Void>> removeSkill(@PathVariable Long id, @PathVariable Long skillId) {
        RemoveSkillFromExperienceCommand command = new RemoveSkillFromExperienceCommand(id, skillId);
        removeSkillHandler.handle(command);
        return ApiResponse.ok("Skill removed successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteWorkExperienceCommand command = new DeleteWorkExperienceCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
