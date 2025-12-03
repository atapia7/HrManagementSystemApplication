package com.upc.hrsystem.web.controllers;

import com.upc.hrsystem.application.academic.info.Command.CreateAcademicInfoCommand;
import com.upc.hrsystem.application.academic.info.Command.DeleteAcademicInfoCommand;
import com.upc.hrsystem.application.academic.info.Command.UpdateAcademicInfoCommand;
import com.upc.hrsystem.application.academic.info.CreateAcademicInfoCommandHandler;
import com.upc.hrsystem.application.academic.info.DeleteAcademicInfoCommandHandler;
import com.upc.hrsystem.application.academic.info.Query.GetAcademicInfoQueryHandler;
import com.upc.hrsystem.application.academic.info.UpdateAcademicInfoCommandHandler;
import com.upc.hrsystem.web.dto.academic.info.AcademicInfoFilter;
import com.upc.hrsystem.web.dto.academic.info.AcademicInfoResponse;
import com.upc.hrsystem.web.dto.academic.info.CreateAcademicInfoRequest;
import com.upc.hrsystem.web.dto.academic.info.UpdateAcademicInfoRequest;
import com.upc.hrsystem.web.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/academic-info")
@RequiredArgsConstructor
@Validated
public class AcademicInfoController {
    private final CreateAcademicInfoCommandHandler createHandler;
    private final UpdateAcademicInfoCommandHandler updateHandler;
    private final DeleteAcademicInfoCommandHandler deleteHandler;
    private final GetAcademicInfoQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateAcademicInfoRequest request) {
        CreateAcademicInfoCommand command = CreateAcademicInfoCommand.builder()
                .appUserId(request.getAppUserId())
                .institutionName(request.getInstitutionName())
                .degree(request.getDegree())
                .fieldOfStudy(request.getFieldOfStudy())
                .educationLevel(request.getEducationLevel())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentlyEnrolled(request.getIsCurrentlyEnrolled())
                .description(request.getDescription())
                .achievements(request.getAchievements())
                .grade(request.getGrade())
                .build();

        Long academicInfoId = createHandler.handle(command);

        return ApiResponse.created(academicInfoId, "Academic info created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateAcademicInfoRequest request) {
        UpdateAcademicInfoCommand command = UpdateAcademicInfoCommand.builder()
                .academicInfoId(id)
                .institutionName(request.getInstitutionName())
                .degree(request.getDegree())
                .fieldOfStudy(request.getFieldOfStudy())
                .educationLevel(request.getEducationLevel())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentlyEnrolled(request.getIsCurrentlyEnrolled())
                .description(request.getDescription())
                .achievements(request.getAchievements())
                .grade(request.getGrade())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AcademicInfoResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(AcademicInfoResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Academic info with id " + id + " not found"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<AcademicInfoResponse>>> getByUserId(@PathVariable Long userId) {
        List<AcademicInfoResponse> academicInfoList = queryHandler.findByAppUserId(userId)
                .stream()
                .map(AcademicInfoResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(academicInfoList);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AcademicInfoResponse>>> getAll(@ModelAttribute AcademicInfoFilter filter) {
        List<AcademicInfoResponse> academicInfoList = queryHandler.findAll(filter)
                .stream()
                .map(AcademicInfoResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(academicInfoList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteAcademicInfoCommand command = new DeleteAcademicInfoCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
