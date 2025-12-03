package com.upc.hrsystem.web.dto.job.offer;

import com.upc.hrsystem.domain.enums.OfferStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobOfferFilter {
    Long applicationId;
    OfferStatus status;
    Long createdById;
    Long approvedById;
    Boolean allowsRemoteWork;
}
