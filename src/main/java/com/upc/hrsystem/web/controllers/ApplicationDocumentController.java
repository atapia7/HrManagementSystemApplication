package com.upc.hrsystem.web.controllers;

import com.upc.hrsystem.application.ApplicationDocument.Command.*;
import com.upc.hrsystem.application.ApplicationDocument.*;
import com.upc.hrsystem.application.ApplicationDocument.Query.GetApplicationDocumentQueryHandler;
import com.upc.hrsystem.domain.enums.DocumentType;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import com.upc.hrsystem.web.dto.ApplicationDocument.ApplicationDocumentFilter;
import com.upc.hrsystem.web.dto.ApplicationDocument.ApplicationDocumentResponse;
import com.upc.hrsystem.web.dto.ApplicationDocument.CreateApplicationDocumentRequest;
import com.upc.hrsystem.web.dto.ApplicationDocument.UpdateApplicationDocumentRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/application-documents")
@RequiredArgsConstructor
@Validated
public class ApplicationDocumentController {
    private final CreateApplicationDocumentCommandHandler createHandler;
    private final UpdateApplicationDocumentCommandHandler updateHandler;
    private final DeleteApplicationDocumentCommandHandler deleteHandler;
    private final MarkAsMainCVCommandHandler markAsMainCVHandler;
    private final MarkAsReviewedCommandHandler markAsReviewedHandler;
    private final GetApplicationDocumentQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateApplicationDocumentRequest request) {
        CreateApplicationDocumentCommand command = CreateApplicationDocumentCommand.builder()
                .applicationId(request.getApplicationId())
                .documentType(request.getDocumentType())
                .fileName(request.getFileName())
                .filePath(request.getFilePath())
                .fileUrl(request.getFileUrl())
                .fileSizeBytes(request.getFileSizeBytes())
                .mimeType(request.getMimeType())
                .isMainCV(request.getIsMainCV())
                .fileHash(request.getFileHash())
                .uploadedById(request.getUploadedById())
                .build();

        Long documentId = createHandler.handle(command);

        return ApiResponse.created(documentId, "Document uploaded successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateApplicationDocumentRequest request) {
        UpdateApplicationDocumentCommand command = UpdateApplicationDocumentCommand.builder()
                .documentId(id)
                .fileName(request.getFileName())
                .filePath(request.getFilePath())
                .fileUrl(request.getFileUrl())
                .fileSizeBytes(request.getFileSizeBytes())
                .mimeType(request.getMimeType())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationDocumentResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(ApplicationDocumentResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Document with id " + id + " not found"));
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<ApiResponse<List<ApplicationDocumentResponse>>> getByApplication(@PathVariable Long applicationId) {
        List<ApplicationDocumentResponse> documents = queryHandler.findByApplicationId(applicationId)
                .stream()
                .map(ApplicationDocumentResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(documents);
    }

    @GetMapping("/application/{applicationId}/type/{documentType}")
    public ResponseEntity<ApiResponse<List<ApplicationDocumentResponse>>> getByApplicationAndType(
            @PathVariable Long applicationId, 
            @PathVariable DocumentType documentType) {
        List<ApplicationDocumentResponse> documents = queryHandler.findByApplicationIdAndDocumentType(applicationId, documentType)
                .stream()
                .map(ApplicationDocumentResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(documents);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicationDocumentResponse>>> getAll(@ModelAttribute ApplicationDocumentFilter filter) {
        List<ApplicationDocumentResponse> documents = queryHandler.findAll(filter)
                .stream()
                .map(ApplicationDocumentResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(documents);
    }

    @PostMapping("/{id}/mark-as-main-cv")
    public ResponseEntity<ApiResponse<Void>> markAsMainCV(@PathVariable Long id) {
        MarkAsMainCVCommand command = new MarkAsMainCVCommand(id);
        markAsMainCVHandler.handle(command);
        return ApiResponse.ok("Document marked as main CV successfully");
    }

    @PostMapping("/{id}/mark-as-reviewed")
    public ResponseEntity<ApiResponse<Void>> markAsReviewed(@PathVariable Long id) {
        MarkAsReviewedCommand command = new MarkAsReviewedCommand(id);
        markAsReviewedHandler.handle(command);
        return ApiResponse.ok("Document marked as reviewed successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteApplicationDocumentCommand command = new DeleteApplicationDocumentCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
