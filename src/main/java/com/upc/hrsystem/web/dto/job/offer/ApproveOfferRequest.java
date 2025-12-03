package com.upc.hrsystem.web.dto.job.offer;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApproveOfferRequest {
    @NotNull(message = "Approver ID is required")
    private Long approvedById;
}
