package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Interview.InterviewService;
import com.upc.hrsystem.domain.enums.InterviewStatus;
import com.upc.hrsystem.infrastructure.DTOs.Interview.*;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewController {

    private final InterviewService interviewService;

    // ==================== GET ====================

    /**
     * Obtener todas las entrevistas
     * GET /api/interviews
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<InterviewResponse>>> getAll() {
        List<InterviewResponse> interviews = interviewService.findAll()
                .stream()
                .map(InterviewResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(interviews);
    }

    /**
     * Obtener entrevista por ID
     * GET /api/interviews/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InterviewResponse>> getById(@PathVariable Long id) {
        InterviewResponse interview = InterviewResponse.from(interviewService.findById(id));
        return ApiResponse.ok(interview);
    }

    /**
     * Obtener entrevistas por Application ID
     * GET /api/interviews/application/{applicationId}
     */
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<ApiResponse<List<InterviewResponse>>> getByApplicationId(@PathVariable Long applicationId) {
        List<InterviewResponse> interviews = interviewService.findByApplicationId(applicationId)
                .stream()
                .map(InterviewResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(interviews);
    }

    /**
     * Obtener entrevistas por Interviewer ID
     * GET /api/interviews/interviewer/{interviewerId}
     */
    @GetMapping("/interviewer/{interviewerId}")
    public ResponseEntity<ApiResponse<List<InterviewResponse>>> getByInterviewerId(@PathVariable Long interviewerId) {
        List<InterviewResponse> interviews = interviewService.findByInterviewerId(interviewerId)
                .stream()
                .map(InterviewResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(interviews);
    }

    /**
     * Obtener entrevistas por estado
     * GET /api/interviews/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<InterviewResponse>>> getByStatus(@PathVariable InterviewStatus status) {
        List<InterviewResponse> interviews = interviewService.findByStatus(status)
                .stream()
                .map(InterviewResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(interviews);
    }

    // ==================== POST ====================

    /**
     * Programa una entrevista y envía email con link de Jitsi Meet
     * POST /api/interviews/schedule
     */
    @PostMapping("/schedule")
    public ResponseEntity<ApiResponse<ScheduleInterviewResponse>> scheduleInterview(
            @Valid @RequestBody ScheduleInterviewRequest request) {
        ScheduleInterviewResponse response = interviewService.scheduleInterview(request);
        return ApiResponse.created(response, "Interview scheduled successfully. Email sent to candidate.");
    }

    // ==================== PUT ====================

    /**
     * Actualizar entrevista
     * PUT /api/interviews/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InterviewResponse>> updateInterview(
            @PathVariable Long id,
            @RequestBody UpdateInterviewRequest request) {
        InterviewResponse response = InterviewResponse.from(
                interviewService.updateInterview(
                        id,
                        request.getInterviewDate(),
                        request.getInterviewTime(),
                        request.getDurationMinutes(),
                        request.getInterviewType(),
                        request.getNotes(),
                        request.getLocation()
                )
        );
        return ApiResponse.ok(response);
    }

    /**
     * Reagendar entrevista
     * PUT /api/interviews/{id}/reschedule
     */
    @PutMapping("/{id}/reschedule")
    public ResponseEntity<ApiResponse<InterviewResponse>> rescheduleInterview(
            @PathVariable Long id,
            @RequestParam String date,
            @RequestParam String time) {
        InterviewResponse response = InterviewResponse.from(
                interviewService.rescheduleInterview(id, date, time)
        );
        return ApiResponse.ok(response);
    }

    /**
     * Completar entrevista con feedback y rating
     * PUT /api/interviews/{id}/complete
     */
    @PutMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<InterviewResponse>> completeInterview(
            @PathVariable Long id,
            @Valid @RequestBody CompleteInterviewRequest request) {
        InterviewResponse response = InterviewResponse.from(
                interviewService.completeInterview(id, request.getFeedback(), request.getRating())
        );
        return ApiResponse.ok(response);
    }

    /**
     * Cancelar entrevista
     * PUT /api/interviews/{id}/cancel
     */
    @PutMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<InterviewResponse>> cancelInterview(@PathVariable Long id) {
        InterviewResponse response = InterviewResponse.from(
                interviewService.cancelInterview(id)
        );
        return ApiResponse.ok(response);
    }

    // ==================== DELETE ====================

    /**
     * Eliminar entrevista
     * DELETE /api/interviews/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteInterview(@PathVariable Long id) {
        interviewService.deleteInterview(id);
        return ApiResponse.noContent();
    }

    // ==================== EMAIL NOTIFICATIONS ====================

    /**
     * Enviar correo de finalista al candidato
     * POST /api/interviews/{id}/notify-finalist
     */
    @PostMapping("/{id}/notify-finalist")
    public ResponseEntity<ApiResponse<Void>> notifyFinalist(
            @PathVariable Long id,
            @RequestBody(required = false) SendInterviewResultRequest request) {
        String customMessage = request != null ? request.getCustomMessage() : null;
        interviewService.sendFinalistNotification(id, customMessage);
        return ApiResponse.ok(null, "Finalist notification sent successfully");
    }

    /**
     * Enviar correo de rechazo al candidato
     * POST /api/interviews/{id}/notify-rejected
     */
    @PostMapping("/{id}/notify-rejected")
    public ResponseEntity<ApiResponse<Void>> notifyRejected(
            @PathVariable Long id,
            @RequestBody(required = false) SendInterviewResultRequest request) {
        String customMessage = request != null ? request.getCustomMessage() : null;
        interviewService.sendRejectedNotification(id, customMessage);
        return ApiResponse.ok(null, "Rejection notification sent successfully");
    }
}

