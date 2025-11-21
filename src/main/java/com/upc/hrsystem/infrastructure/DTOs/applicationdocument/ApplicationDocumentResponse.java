package com.upc.hrsystem.infrastructure.DTOs.applicationdocument;

import com.upc.hrsystem.domain.enums.DocumentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationDocumentResponse {
    private Long id;
    private Long applicationId;
    private DocumentType documentType;
    private String fileName;
    private String filePath;
    private String fileSize;
    private String description;
    private LocalDateTime uploadedAt;
    private LocalDateTime createdAt;
}
