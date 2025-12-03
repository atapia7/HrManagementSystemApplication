package com.upc.hrsystem.web.dto.job.offer;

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
