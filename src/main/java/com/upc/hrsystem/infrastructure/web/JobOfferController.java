package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.JobOffer.*;
import com.upc.hrsystem.application.JobOffer.Command.*;
import com.upc.hrsystem.application.JobOffer.Query.GetJobOfferQueryHandler;
import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.infrastructure.DTOs.JobOffer.*;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/job-offers")
@RequiredArgsConstructor
@Validated
public class JobOfferController {
    private final CreateJobOfferCommandHandler createHandler;
    private final UpdateSalaryCommandHandler updateSalaryHandler;
    private final DeleteJobOfferCommandHandler deleteHandler;
    private final SendOfferCommandHandler sendHandler;
    private final AcceptOfferCommandHandler acceptHandler;
    private final RejectOfferCommandHandler rejectHandler;
    private final StartNegotiationCommandHandler startNegotiationHandler;
    private final WithdrawOfferCommandHandler withdrawHandler;
    private final ApproveOfferCommandHandler approveHandler;
    private final GetJobOfferQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateJobOfferRequest request) {
        CreateJobOfferCommand command = CreateJobOfferCommand.builder()
                .applicationId(request.getApplicationId())
                .offeredSalary(request.getOfferedSalary())
                .salaryCurrency(request.getSalaryCurrency())
                .salaryPeriod(request.getSalaryPeriod())
                .variableCompensation(request.getVariableCompensation())
                .benefits(request.getBenefits())
                .proposedStartDate(request.getProposedStartDate())
                .workLocation(request.getWorkLocation())
                .allowsRemoteWork(request.getAllowsRemoteWork())
                .remoteWorkPercentage(request.getRemoteWorkPercentage())
                .termsAndConditions(request.getTermsAndConditions())
                .contractDurationMonths(request.getContractDurationMonths())
                .probationPeriodDays(request.getProbationPeriodDays())
                .annualLeaveDays(request.getAnnualLeaveDays())
                .expiresAt(request.getExpiresAt())
                .internalNotes(request.getInternalNotes())
                .createdById(request.getCreatedById())
                .build();

        Long offerId = createHandler.handle(command);

        return ApiResponse.created(offerId, "Job offer created successfully");
    }

    @PutMapping("/{id}/salary")
    public ResponseEntity<ApiResponse<Void>> updateSalary(@PathVariable Long id, @Valid @RequestBody UpdateSalaryRequest request) {
        UpdateSalaryCommand command = UpdateSalaryCommand.builder()
                .offerId(id)
                .offeredSalary(request.getOfferedSalary())
                .variableCompensation(request.getVariableCompensation())
                .build();

        updateSalaryHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JobOfferResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(JobOfferResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Job offer with id " + id + " not found"));
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<ApiResponse<List<JobOfferResponse>>> getByApplication(@PathVariable Long applicationId) {
        List<JobOfferResponse> offers = queryHandler.findByApplicationId(applicationId)
                .stream()
                .map(JobOfferResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(offers);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<JobOfferResponse>>> getByStatus(@PathVariable OfferStatus status) {
        List<JobOfferResponse> offers = queryHandler.findByStatus(status)
                .stream()
                .map(JobOfferResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(offers);
    }

    @GetMapping("/creator/{userId}")
    public ResponseEntity<ApiResponse<List<JobOfferResponse>>> getByCreator(@PathVariable Long userId) {
        List<JobOfferResponse> offers = queryHandler.findByOfferedByUserId(userId)
                .stream()
                .map(JobOfferResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(offers);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<JobOfferResponse>>> getAll(@ModelAttribute JobOfferFilter filter) {
        List<JobOfferResponse> offers = queryHandler.findAll(filter)
                .stream()
                .map(JobOfferResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(offers);
    }

    // Lifecycle management endpoints
    @PostMapping("/{id}/send")
    public ResponseEntity<ApiResponse<Void>> send(@PathVariable Long id) {
        SendOfferCommand command = new SendOfferCommand(id);
        sendHandler.handle(command);
        return ApiResponse.ok("Offer sent successfully");
    }

    @PostMapping("/{id}/accept")
    public ResponseEntity<ApiResponse<Void>> accept(@PathVariable Long id, @Valid @RequestBody CandidateResponseRequest request) {
        AcceptOfferCommand command = new AcceptOfferCommand(id, request.getCandidateResponse());
        acceptHandler.handle(command);
        return ApiResponse.ok("Offer accepted successfully");
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<Void>> reject(@PathVariable Long id, @Valid @RequestBody CandidateResponseRequest request) {
        RejectOfferCommand command = new RejectOfferCommand(id, request.getCandidateResponse());
        rejectHandler.handle(command);
        return ApiResponse.ok("Offer rejected successfully");
    }

    @PostMapping("/{id}/start-negotiation")
    public ResponseEntity<ApiResponse<Void>> startNegotiation(@PathVariable Long id) {
        StartNegotiationCommand command = new StartNegotiationCommand(id);
        startNegotiationHandler.handle(command);
        return ApiResponse.ok("Negotiation started successfully");
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<ApiResponse<Void>> withdraw(@PathVariable Long id) {
        WithdrawOfferCommand command = new WithdrawOfferCommand(id);
        withdrawHandler.handle(command);
        return ApiResponse.ok("Offer withdrawn successfully");
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<Void>> approve(@PathVariable Long id, @Valid @RequestBody ApproveOfferRequest request) {
        ApproveOfferCommand command = new ApproveOfferCommand(id, request.getApprovedById());
        approveHandler.handle(command);
        return ApiResponse.ok("Offer approved successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteJobOfferCommand command = new DeleteJobOfferCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
