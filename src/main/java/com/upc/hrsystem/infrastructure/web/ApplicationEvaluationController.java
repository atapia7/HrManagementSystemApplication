package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.ApplicationEvaluation.Command.CreateApplicationEvaluationCommand;
import com.upc.hrsystem.application.ApplicationEvaluation.Command.DeleteApplicationEvaluationCommand;
import com.upc.hrsystem.application.ApplicationEvaluation.Command.UpdateApplicationEvaluationCommand;
import com.upc.hrsystem.application.ApplicationEvaluation.CreateApplicationEvaluationCommandHandler;
import com.upc.hrsystem.application.ApplicationEvaluation.DeleteApplicationEvaluationCommandHandler;
import com.upc.hrsystem.application.ApplicationEvaluation.Query.GetApplicationEvaluationQueryHandler;
import com.upc.hrsystem.application.ApplicationEvaluation.UpdateApplicationEvaluationCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationEvaluation.ApplicationEvaluationResponse;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationEvaluation.CreateApplicationEvaluationRequest;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationEvaluation.UpdateApplicationEvaluationRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/application-evaluations")
@RequiredArgsConstructor
@Validated
public class ApplicationEvaluationController {
    private final CreateApplicationEvaluationCommandHandler createHandler;
    private final UpdateApplicationEvaluationCommandHandler updateHandler;
    private final DeleteApplicationEvaluationCommandHandler deleteHandler;
    private final GetApplicationEvaluationQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateApplicationEvaluationRequest request) {
        CreateApplicationEvaluationCommand command = CreateApplicationEvaluationCommand.builder()
                .advertisementAppUserId(request.getAdvertisementAppUserId())
                .evaluatorId(request.getEvaluatorId())
                .rating(request.getRating())
                .comments(request.getComments())
                .evaluationDate(request.getEvaluationDate())
                .evaluationType(request.getEvaluationType())
                .build();

        Long evaluationId = createHandler.handle(command);

        return ApiResponse.created(evaluationId, "ApplicationEvaluation created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateApplicationEvaluationRequest request) {
        UpdateApplicationEvaluationCommand command = UpdateApplicationEvaluationCommand.builder()
                .applicationEvaluationId(id)
                .rating(request.getRating())
                .comments(request.getComments())
                .evaluationDate(request.getEvaluationDate())
                .evaluationType(request.getEvaluationType())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationEvaluationResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(ApplicationEvaluationResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("ApplicationEvaluation with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicationEvaluationResponse>>> getAll() {
        List<ApplicationEvaluationResponse> evaluations = queryHandler.findAll()
                .stream()
                .map(ApplicationEvaluationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(evaluations);
    }

    @GetMapping("/application/{advertisementAppUserId}")
    public ResponseEntity<ApiResponse<List<ApplicationEvaluationResponse>>> getByApplication(@PathVariable Long advertisementAppUserId) {
        List<ApplicationEvaluationResponse> evaluations = queryHandler.findByAdvertisementAppUserId(advertisementAppUserId)
                .stream()
                .map(ApplicationEvaluationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(evaluations);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteApplicationEvaluationCommand command = new DeleteApplicationEvaluationCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

