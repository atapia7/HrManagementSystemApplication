package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Interview.Command.CreateInterviewCommand;
import com.upc.hrsystem.application.Interview.Command.DeleteInterviewCommand;
import com.upc.hrsystem.application.Interview.Command.UpdateInterviewCommand;
import com.upc.hrsystem.application.Interview.CreateInterviewCommandHandler;
import com.upc.hrsystem.application.Interview.DeleteInterviewCommandHandler;
import com.upc.hrsystem.application.Interview.Query.GetInterviewQueryHandler;
import com.upc.hrsystem.application.Interview.UpdateInterviewCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.Interview.CreateInterviewRequest;
import com.upc.hrsystem.infrastructure.DTOs.Interview.InterviewResponse;
import com.upc.hrsystem.infrastructure.DTOs.Interview.UpdateInterviewRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
@Validated
public class InterviewController {
    private final CreateInterviewCommandHandler createHandler;
    private final UpdateInterviewCommandHandler updateHandler;
    private final DeleteInterviewCommandHandler deleteHandler;
    private final GetInterviewQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateInterviewRequest request) {
        CreateInterviewCommand command = CreateInterviewCommand.builder()
                .advertisementAppUserId(request.getAdvertisementAppUserId())
                .scheduledDate(request.getScheduledDate())
                .interviewerId(request.getInterviewerId())
                .location(request.getLocation())
                .interviewType(request.getInterviewType())
                .notes(request.getNotes())
                .build();

        Long interviewId = createHandler.handle(command);

        return ApiResponse.created(interviewId, "Interview created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateInterviewRequest request) {
        UpdateInterviewCommand command = UpdateInterviewCommand.builder()
                .interviewId(id)
                .scheduledDate(request.getScheduledDate())
                .location(request.getLocation())
                .interviewType(request.getInterviewType())
                .notes(request.getNotes())
                .isCompleted(request.getIsCompleted())
                .completedDate(request.getCompletedDate())
                .feedback(request.getFeedback())
                .notificationSent(request.getNotificationSent())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InterviewResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(InterviewResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Interview with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InterviewResponse>>> getAll() {
        List<InterviewResponse> interviews = queryHandler.findAll()
                .stream()
                .map(InterviewResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(interviews);
    }

    @GetMapping("/application/{advertisementAppUserId}")
    public ResponseEntity<ApiResponse<List<InterviewResponse>>> getByApplication(@PathVariable Long advertisementAppUserId) {
        List<InterviewResponse> interviews = queryHandler.findByAdvertisementAppUserId(advertisementAppUserId)
                .stream()
                .map(InterviewResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(interviews);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteInterviewCommand command = new DeleteInterviewCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

