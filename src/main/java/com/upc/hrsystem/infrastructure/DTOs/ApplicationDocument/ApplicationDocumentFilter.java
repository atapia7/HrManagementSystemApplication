package com.upc.hrsystem.infrastructure.DTOs.ApplicationDocument;

import com.upc.hrsystem.domain.enums.DocumentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationDocumentFilter {
    Long applicationId;
    DocumentType documentType;
    Boolean isMainCV;
    Boolean isReviewed;
    Long uploadedById;
}
