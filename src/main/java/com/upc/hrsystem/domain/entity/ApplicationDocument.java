package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.DocumentType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Representa un documento adjunto a una aplicación.
 * Permite múltiples documentos por aplicación (CVs, certificados, portafolios, etc.)
 */
@Entity
@Table(name = "application_documents", indexes = {
    @Index(name = "idx_app_doc_application", columnList = "application_id"),
    @Index(name = "idx_app_doc_type", columnList = "document_type"),
    @Index(name = "idx_app_doc_main_cv", columnList = "is_main_cv")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationDocument {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Aplicación a la que pertenece este documento
     * NOTA: Cuando renombremos Application a Application, actualizar esta referencia
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", nullable = false, length = 50)
    private DocumentType documentType;
    
    @Column(nullable = false, length = 255)
    private String fileName;
    
    /**
     * Ruta del archivo en el sistema de archivos o storage
     */
    @Column(nullable = false, length = 500)
    private String filePath;
    
    /**
     * URL pública del archivo (si está en cloud storage)
     */
    @Column(length = 500)
    private String fileUrl;
    
    /**
     * Tamaño del archivo en bytes
     */
    @Column(nullable = false)
    private Long fileSizeBytes;
    
    /**
     * Tipo MIME del archivo (application/pdf, image/jpeg, etc.)
     */
    @Column(length = 100)
    private String mimeType;
    
    /**
     * Indica si este es el CV principal del candidato
     * Solo un documento puede ser el CV principal por aplicación
     */
    @Column(name = "is_main_cv", nullable = false)
    private boolean isMainCV;
    
    /**
     * Hash MD5 o SHA del archivo para verificar integridad
     */
    @Column(length = 64)
    private String fileHash;
    
    /**
     * Indica si el documento ha sido revisado por un reclutador
     */
    @Column(nullable = false)
    private boolean isReviewed;
    
    /**
     * Fecha de revisión
     */
    private LocalDateTime reviewedAt;
    
    /**
     * Usuario que subió el documento
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "uploaded_by_user_id")
    private AppUser uploadedBy;
    
    private LocalDateTime uploadedAt;
    private LocalDateTime updatedAt;
    
    private ApplicationDocument(Application application, DocumentType documentType,
                               String fileName, String filePath, String fileUrl,
                               Long fileSizeBytes, String mimeType, boolean isMainCV,
                               String fileHash, AppUser uploadedBy) {
        this.application = application;
        this.documentType = documentType;
        this.fileName = fileName;
        this.filePath = filePath;
        this.fileUrl = fileUrl;
        this.fileSizeBytes = fileSizeBytes;
        this.mimeType = mimeType;
        this.isMainCV = isMainCV;
        this.fileHash = fileHash;
        this.uploadedBy = uploadedBy;
        this.isReviewed = false;
        this.uploadedAt = LocalDateTime.now();
        this.updatedAt = null;
    }
    
    public static ApplicationDocument create(Application application, DocumentType documentType,
                                            String fileName, String filePath, String fileUrl,
                                            Long fileSizeBytes, String mimeType, boolean isMainCV,
                                            String fileHash, AppUser uploadedBy) {
        if (application == null) {
            throw new IllegalArgumentException("Application is required");
        }
        if (documentType == null) {
            throw new IllegalArgumentException("Document type is required");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name is required");
        }
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path is required");
        }
        if (fileSizeBytes == null || fileSizeBytes <= 0) {
            throw new IllegalArgumentException("File size must be greater than 0");
        }
        
        return new ApplicationDocument(application, documentType, fileName, filePath, fileUrl,
                                      fileSizeBytes, mimeType, isMainCV, fileHash, uploadedBy);
    }
    
    public void markAsMainCV() {
        this.isMainCV = true;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void unmarkAsMainCV() {
        this.isMainCV = false;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void markAsReviewed() {
        this.isReviewed = true;
        this.reviewedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateFileInfo(String fileName, String filePath, String fileUrl, Long fileSizeBytes, String mimeType) {
        if (fileName != null && !fileName.trim().isEmpty()) {
            this.fileName = fileName;
        }
        if (filePath != null && !filePath.trim().isEmpty()) {
            this.filePath = filePath;
        }
        if (fileUrl != null) {
            this.fileUrl = fileUrl;
        }
        if (fileSizeBytes != null && fileSizeBytes > 0) {
            this.fileSizeBytes = fileSizeBytes;
        }
        if (mimeType != null) {
            this.mimeType = mimeType;
        }
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Obtiene el tamaño del archivo en formato legible
     */
    public String getFormattedFileSize() {
        if (fileSizeBytes < 1024) {
            return fileSizeBytes + " B";
        } else if (fileSizeBytes < 1024 * 1024) {
            return String.format("%.2f KB", fileSizeBytes / 1024.0);
        } else {
            return String.format("%.2f MB", fileSizeBytes / (1024.0 * 1024.0));
        }
    }
}
