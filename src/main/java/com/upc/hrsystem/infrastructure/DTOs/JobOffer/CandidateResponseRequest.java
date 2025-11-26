package com.upc.hrsystem.infrastructure.DTOs.JobOffer;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CandidateResponseRequest {
    @Size(max = 2000, message = "Response must not exceed 2000 characters")
    private String candidateResponse;
}
