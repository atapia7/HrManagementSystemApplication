package com.upc.hrsystem.web.controllers;

import com.upc.hrsystem.application.Skill.*;
import com.upc.hrsystem.application.Skill.Command.*;
import com.upc.hrsystem.application.Skill.Query.GetSkillQueryHandler;
import com.upc.hrsystem.domain.enums.SkillCategory;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import com.upc.hrsystem.web.dto.Skill.CreateSkillRequest;
import com.upc.hrsystem.web.dto.Skill.SkillFilter;
import com.upc.hrsystem.web.dto.Skill.SkillResponse;
import com.upc.hrsystem.web.dto.Skill.UpdateSkillRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
@Validated
public class SkillController {
    private final CreateSkillCommandHandler createHandler;
    private final UpdateSkillCommandHandler updateHandler;
    private final DeleteSkillCommandHandler deleteHandler;
    private final ActivateSkillCommandHandler activateHandler;
    private final DeactivateSkillCommandHandler deactivateHandler;
    private final GetSkillQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateSkillRequest request) {
        CreateSkillCommand command = CreateSkillCommand.builder()
                .name(request.getName())
                .category(request.getCategory())
                .description(request.getDescription())
                .relatedJobCategoryId(request.getRelatedJobCategoryId())
                .build();

        Long skillId = createHandler.handle(command);

        return ApiResponse.created(skillId, "Skill created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateSkillRequest request) {
        UpdateSkillCommand command = UpdateSkillCommand.builder()
                .skillId(id)
                .name(request.getName())
                .category(request.getCategory())
                .description(request.getDescription())
                .relatedJobCategoryId(request.getRelatedJobCategoryId())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SkillResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(SkillResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Skill with id " + id + " not found"));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<SkillResponse>> getByName(@PathVariable String name) {
        return queryHandler.findByName(name)
                .map(SkillResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Skill with name '" + name + "' not found"));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<SkillResponse>>> getByCategory(@PathVariable SkillCategory category) {
        List<SkillResponse> skills = queryHandler.findByCategory(category)
                .stream()
                .map(SkillResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(skills);
    }

    @GetMapping("/active/{isActive}")
    public ResponseEntity<ApiResponse<List<SkillResponse>>> getByIsActive(@PathVariable boolean isActive) {
        List<SkillResponse> skills = queryHandler.findByIsActive(isActive)
                .stream()
                .map(SkillResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(skills);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SkillResponse>>> getAll(@ModelAttribute SkillFilter filter) {
        List<SkillResponse> skills = queryHandler.findAll(filter)
                .stream()
                .map(SkillResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(skills);
    }

    @PostMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activate(@PathVariable Long id) {
        ActivateSkillCommand command = new ActivateSkillCommand(id);
        activateHandler.handle(command);
        return ApiResponse.ok("Skill activated successfully");
    }

    @PostMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {
        DeactivateSkillCommand command = new DeactivateSkillCommand(id);
        deactivateHandler.handle(command);
        return ApiResponse.ok("Skill deactivated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteSkillCommand command = new DeleteSkillCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
