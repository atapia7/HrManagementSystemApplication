package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.ApplicationStatusHistory.CreateApplicationStatusHistoryCommandHandler;
import com.upc.hrsystem.application.ApplicationStatusHistory.DeleteApplicationStatusHistoryCommandHandler;
import com.upc.hrsystem.application.ApplicationStatusHistory.Command.CreateApplicationStatusHistoryCommand;
import com.upc.hrsystem.application.ApplicationStatusHistory.Command.DeleteApplicationStatusHistoryCommand;
import com.upc.hrsystem.application.ApplicationStatusHistory.Query.GetApplicationStatusHistoryQueryHandler;
import com.upc.hrsystem.domain.entity.ApplicationStatusHistory;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory.ApplicationStatusHistoryFilter;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory.ApplicationStatusHistoryResponse;
import com.upc.hrsystem.infrastructure.DTOs.ApplicationStatusHistory.CreateApplicationStatusHistoryRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/application-status-history")
@RequiredArgsConstructor
public class ApplicationStatusHistoryController {

    private final CreateApplicationStatusHistoryCommandHandler createHandler;
    private final DeleteApplicationStatusHistoryCommandHandler deleteHandler;
    private final GetApplicationStatusHistoryQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> create(
            @Valid @RequestBody CreateApplicationStatusHistoryRequest request) {
        CreateApplicationStatusHistoryCommand command = CreateApplicationStatusHistoryCommand.builder()
                .applicationId(request.getApplicationId())
                .fromStatus(request.getFromStatus())
                .toStatus(request.getToStatus())
                .reason(request.getReason())
                .comments(request.getComments())
                .changedByUserId(request.getChangedByUserId())
                .recruitmentStageId(request.getRecruitmentStageId())
                .isAutomated(request.isAutomated())
                .build();

        ApplicationStatusHistory statusHistory = createHandler.handle(command);

        return ApiResponse.ok("Status history created successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationStatusHistoryResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(history -> ResponseEntity.ok(
                        ApiResponse.ok(ApplicationStatusHistoryResponse.fromEntity(history))))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error(HttpStatus.UNPROCESSABLE_ENTITY,"ApplicationStatusHistory not found",null))).getBody();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicationStatusHistoryResponse>>> getAll(
            @RequestParam(required = false) Long applicationId,
            @RequestParam(required = false) String fromStatus,
            @RequestParam(required = false) String toStatus,
            @RequestParam(required = false) Long changedByUserId,
            @RequestParam(required = false) Boolean isAutomated,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime changedAfter,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime changedBefore) {

        ApplicationStatusHistoryFilter filter = ApplicationStatusHistoryFilter.builder()
                .applicationId(applicationId)
                .fromStatus(fromStatus != null ? ApplicationStatus.valueOf(fromStatus) : null)
                .toStatus(toStatus != null ? ApplicationStatus.valueOf(toStatus) : null)
                .changedByUserId(changedByUserId)
                .isAutomated(isAutomated)
                .changedAfter(changedAfter)
                .changedBefore(changedBefore)
                .build();

        List<ApplicationStatusHistoryResponse> histories = queryHandler.findAll(filter).stream()
                .map(ApplicationStatusHistoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(histories);
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<ApiResponse<List<ApplicationStatusHistoryResponse>>> getByApplicationId(
            @PathVariable Long applicationId) {
        List<ApplicationStatusHistoryResponse> histories = queryHandler
                .findByApplicationId(applicationId).stream()
                .map(ApplicationStatusHistoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(histories);
    }

    @GetMapping("/status/{toStatus}")
    public ResponseEntity<ApiResponse<List<ApplicationStatusHistoryResponse>>> getByToStatus(
            @PathVariable String toStatus) {
        List<ApplicationStatusHistoryResponse> histories = queryHandler
                .findByToStatus(ApplicationStatus.valueOf(toStatus)).stream()
                .map(ApplicationStatusHistoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(histories);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<ApplicationStatusHistoryResponse>>> getByChangedByUserId(
            @PathVariable Long userId) {
        List<ApplicationStatusHistoryResponse> histories = queryHandler
                .findByChangedByUserId(userId).stream()
                .map(ApplicationStatusHistoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(histories);
    }

    @GetMapping("/automated")
    public ResponseEntity<ApiResponse<List<ApplicationStatusHistoryResponse>>> getByIsAutomated(
            @RequestParam(defaultValue = "true") Boolean isAutomated) {
        List<ApplicationStatusHistoryResponse> histories = queryHandler
                .findByIsAutomated(isAutomated).stream()
                .map(ApplicationStatusHistoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ApiResponse.ok(histories);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        deleteHandler.handle(new DeleteApplicationStatusHistoryCommand(id));
        return ApiResponse.ok("Status history deleted successfully");
    }
}
