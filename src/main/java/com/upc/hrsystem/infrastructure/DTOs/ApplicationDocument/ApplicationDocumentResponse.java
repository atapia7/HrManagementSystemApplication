package com.upc.hrsystem.infrastructure.DTOs.ApplicationDocument;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.enums.DocumentType;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class ApplicationDocumentResponse {
    Long id;
    Long applicationId;
    DocumentType documentType;
    String fileName;
    String filePath;
    String fileUrl;
    Long fileSizeBytes;
    String formattedFileSize;
    String mimeType;
    boolean isMainCV;
    String fileHash;
    boolean isReviewed;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime reviewedAt;
    Long uploadedById;
    String uploadedByName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime uploadedAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updatedAt;

    public static ApplicationDocumentResponse from(ApplicationDocument document) {
        return ApplicationDocumentResponse.builder()
                .id(document.getId())
                .applicationId(document.getApplication().getId())
                .documentType(document.getDocumentType())
                .fileName(document.getFileName())
                .filePath(document.getFilePath())
                .fileUrl(document.getFileUrl())
                .fileSizeBytes(document.getFileSizeBytes())
                .formattedFileSize(document.getFormattedFileSize())
                .mimeType(document.getMimeType())
                .isMainCV(document.isMainCV())
                .fileHash(document.getFileHash())
                .isReviewed(document.isReviewed())
                .reviewedAt(document.getReviewedAt())
                .uploadedById(document.getUploadedBy() != null ? document.getUploadedBy().getId() : null)
                .uploadedByName(document.getUploadedBy() != null ?
                    document.getUploadedBy().getFirstName() + " " + document.getUploadedBy().getLastName() : null)
                .uploadedAt(document.getUploadedAt())
                .updatedAt(document.getUpdatedAt())
                .build();
    }
}
