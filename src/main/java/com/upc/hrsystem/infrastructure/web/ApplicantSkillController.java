package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.ApplicantSkill.*;
import com.upc.hrsystem.application.ApplicantSkill.Command.*;
import com.upc.hrsystem.application.ApplicantSkill.Query.GetApplicantSkillQueryHandler;
import com.upc.hrsystem.domain.entity.ApplicantSkill;
import com.upc.hrsystem.infrastructure.DTOs.ApplicantSkill.*;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/applicant-skills")
@RequiredArgsConstructor
public class ApplicantSkillController {

    private final CreateApplicantSkillCommandHandler createHandler;
    private final UpdateApplicantSkillCommandHandler updateHandler;
    private final DeleteApplicantSkillCommandHandler deleteHandler;
    private final VerifySkillCommandHandler verifyHandler;
    private final UnverifySkillCommandHandler unverifyHandler;
    private final FeatureSkillCommandHandler featureHandler;
    private final UnfeatureSkillCommandHandler unfeatureHandler;
    private final GetApplicantSkillQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> create(
            @Valid @RequestBody CreateApplicantSkillRequest request) {
        CreateApplicantSkillCommand command = new CreateApplicantSkillCommand(
                request.getApplicantId(),
                request.getSkillId(),
                request.getProficiencyLevel(),
                request.getYearsOfExperience(),
                request.isVerified(),
                request.getVerificationMethod(),
                request.getNotes(),
                request.isFeatured()
        );
        
        ApplicantSkill applicantSkill = createHandler.handle(command);
        return ApiResponse.ok(null);
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicantSkillResponse>>> getAll(
            @RequestParam(required = false) Long applicantId,
            @RequestParam(required = false) Long skillId,
            @RequestParam(required = false) String proficiencyLevel,
            @RequestParam(required = false) Boolean isVerified,
            @RequestParam(required = false) Boolean isFeatured,
            @RequestParam(required = false) Integer minYearsOfExperience) {
        
        ApplicantSkillFilter filter = ApplicantSkillFilter.builder()
                .applicantId(applicantId)
                .skillId(skillId)
                .proficiencyLevel(proficiencyLevel != null ? 
                        com.upc.hrsystem.domain.enums.ProficiencyLevel.valueOf(proficiencyLevel) : null)
                .isVerified(isVerified)
                .isFeatured(isFeatured)
                .minYearsOfExperience(minYearsOfExperience)
                .build();
        
        List<ApplicantSkillResponse> skills = queryHandler.findAll(filter).stream()
                .map(ApplicantSkillResponse::fromEntity)
                .collect(Collectors.toList());
        
        return ApiResponse.ok(skills);
    }

    @GetMapping("/applicant/{applicantId}")
    public ResponseEntity<ApiResponse<List<ApplicantSkillResponse>>> getByApplicantId(
            @PathVariable Long applicantId) {
        List<ApplicantSkillResponse> skills = queryHandler.findByApplicantId(applicantId).stream()
                .map(ApplicantSkillResponse::fromEntity)
                .collect(Collectors.toList());
        
        return ApiResponse.ok(skills);
    }

    @GetMapping("/skill/{skillId}")
    public ResponseEntity<ApiResponse<List<ApplicantSkillResponse>>> getBySkillId(
            @PathVariable Long skillId) {
        List<ApplicantSkillResponse> skills = queryHandler.findBySkillId(skillId).stream()
                .map(ApplicantSkillResponse::fromEntity)
                .collect(Collectors.toList());
        
        return ApiResponse.ok(skills);
    }

    @GetMapping("/proficiency/{proficiencyLevel}")
    public ResponseEntity<ApiResponse<List<ApplicantSkillResponse>>> getByProficiencyLevel(
            @PathVariable String proficiencyLevel) {
        List<ApplicantSkillResponse> skills = queryHandler
                .findByProficiencyLevel(proficiencyLevel).stream()
                .map(ApplicantSkillResponse::fromEntity)
                .collect(Collectors.toList());
        
        return ApiResponse.ok(skills);
    }

    @GetMapping("/verified")
    public ResponseEntity<ApiResponse<List<ApplicantSkillResponse>>> getVerified(
            @RequestParam(defaultValue = "true") Boolean isVerified) {
        List<ApplicantSkillResponse> skills = queryHandler.findByIsVerified(isVerified).stream()
                .map(ApplicantSkillResponse::fromEntity)
                .collect(Collectors.toList());
        
        return ApiResponse.ok(skills);
    }

    @GetMapping("/featured")
    public ResponseEntity<ApiResponse<List<ApplicantSkillResponse>>> getFeatured(
            @RequestParam(defaultValue = "true") Boolean isFeatured) {
        List<ApplicantSkillResponse> skills = queryHandler.findByIsFeatured(isFeatured).stream()
                .map(ApplicantSkillResponse::fromEntity)
                .collect(Collectors.toList());
        
        return ApiResponse.ok(skills);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicantSkillResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateApplicantSkillRequest request) {
        UpdateApplicantSkillCommand command = new UpdateApplicantSkillCommand(
                id,
                request.getProficiencyLevel(),
                request.getYearsOfExperience(),
                request.getNotes()
        );
        
        ApplicantSkill applicantSkill = updateHandler.handle(command);
        return ApiResponse.ok(
                ApplicantSkillResponse.fromEntity(applicantSkill));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        deleteHandler.handle(new DeleteApplicantSkillCommand(id));
        return ApiResponse.ok("Applicant skill deleted successfully");
    }

    // Special endpoints
    @PostMapping("/{id}/verify")
    public ResponseEntity<ApiResponse<String>> verify(
            @PathVariable Long id,
            @Valid @RequestBody VerifySkillRequest request) {
        VerifySkillCommand command = new VerifySkillCommand(id, request.getVerificationMethod());
        ApplicantSkill applicantSkill = verifyHandler.handle(command);

        return ApiResponse.ok("Skill verified successfully");
    }

    @PostMapping("/{id}/unverify")
    public ResponseEntity<ApiResponse<ApplicantSkillResponse>> unverify(@PathVariable Long id) {
        ApplicantSkill applicantSkill = unverifyHandler.handle(new UnverifySkillCommand(id));
        
        return ApiResponse.ok(
                ApplicantSkillResponse.fromEntity(applicantSkill));
    }

    @PostMapping("/{id}/feature")
    public ResponseEntity<ApiResponse<ApplicantSkillResponse>> feature(@PathVariable Long id) {
        ApplicantSkill applicantSkill = featureHandler.handle(new FeatureSkillCommand(id));
        
        return ApiResponse.ok(ApplicantSkillResponse.fromEntity(applicantSkill));
    }

    @PostMapping("/{id}/unfeature")
    public ResponseEntity<ApiResponse<ApplicantSkillResponse>> unfeature(@PathVariable Long id) {
        ApplicantSkill applicantSkill = unfeatureHandler.handle(new UnfeatureSkillCommand(id));
        
        return ApiResponse.ok(ApplicantSkillResponse.fromEntity(applicantSkill));
    }
}
