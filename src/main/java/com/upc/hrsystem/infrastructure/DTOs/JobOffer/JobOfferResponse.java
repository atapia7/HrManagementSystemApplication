package com.upc.hrsystem.infrastructure.DTOs.JobOffer;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.JobOffer;
import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.domain.enums.SalaryPeriod;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Value
@Builder
public class JobOfferResponse {
    Long id;
    Long applicationId;
    BigDecimal offeredSalary;
    String salaryCurrency;
    SalaryPeriod salaryPeriod;
    BigDecimal variableCompensation;
    BigDecimal totalCompensation;
    String benefits;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate proposedStartDate;
    String workLocation;
    boolean allowsRemoteWork;
    Integer remoteWorkPercentage;
    String termsAndConditions;
    Integer contractDurationMonths;
    Integer probationPeriodDays;
    Integer annualLeaveDays;
    OfferStatus status;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime sentAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime expiresAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime respondedAt;
    String candidateResponse;
    String internalNotes;
    Long createdById;
    String createdByName;
    Long approvedById;
    String approvedByName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime approvedAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;
    Boolean isExpired;

    public static JobOfferResponse from(JobOffer offer) {
        return JobOfferResponse.builder()
                .id(offer.getId())
                .applicationId(offer.getApplication().getId())
                .offeredSalary(offer.getOfferedSalary())
                .salaryCurrency(offer.getSalaryCurrency())
                .salaryPeriod(offer.getSalaryPeriod())
                .variableCompensation(offer.getVariableCompensation())
                .totalCompensation(offer.getTotalCompensation())
                .benefits(offer.getBenefits())
                .proposedStartDate(offer.getProposedStartDate())
                .workLocation(offer.getWorkLocation())
                .allowsRemoteWork(offer.isAllowsRemoteWork())
                .remoteWorkPercentage(offer.getRemoteWorkPercentage())
                .termsAndConditions(offer.getTermsAndConditions())
                .contractDurationMonths(offer.getContractDurationMonths())
                .probationPeriodDays(offer.getProbationPeriodDays())
                .annualLeaveDays(offer.getAnnualLeaveDays())
                .status(offer.getStatus())
                .sentAt(offer.getSentAt())
                .expiresAt(offer.getExpiresAt())
                .respondedAt(offer.getRespondedAt())
                .candidateResponse(offer.getCandidateResponse())
                .internalNotes(offer.getInternalNotes())
                .createdById(offer.getCreatedBy() != null ? offer.getCreatedBy().getId() : null)
                .createdByName(offer.getCreatedBy() != null ?
                    offer.getCreatedBy().getFirstName() + " " + offer.getCreatedBy().getLastName() : null)
                .approvedById(offer.getApprovedBy() != null ? offer.getApprovedBy().getId() : null)
                .approvedByName(offer.getApprovedBy() != null ?
                    offer.getApprovedBy().getFirstName() + " " + offer.getApprovedBy().getLastName() : null)
                .approvedAt(offer.getApprovedAt())
                .createdAt(offer.getCreatedAt())
                .updatedAt(offer.getUpdatedAt())
                .isExpired(offer.isExpired())
                .build();
    }
}
