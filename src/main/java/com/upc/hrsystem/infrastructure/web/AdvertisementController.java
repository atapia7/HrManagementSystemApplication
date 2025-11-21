package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Advertisement.Command.CreateAdvertisementCommand;
import com.upc.hrsystem.application.Advertisement.Command.DeleteAdvertisementCommand;
import com.upc.hrsystem.application.Advertisement.Command.UpdateAdvertisementCommand;
import com.upc.hrsystem.application.Advertisement.CreateAdvertisementCommandHandler;
import com.upc.hrsystem.application.Advertisement.DeleteAdvertisementCommandHandler;
import com.upc.hrsystem.application.Advertisement.Query.GetAdvertisementQueryHandler;
import com.upc.hrsystem.application.Advertisement.UpdateAdvertisementCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.Advertisement.AdvertisementResponse;
import com.upc.hrsystem.infrastructure.DTOs.Advertisement.CreateAdvertisementRequest;
import com.upc.hrsystem.infrastructure.DTOs.Advertisement.UpdateAdvertisementRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/advertisements")
@RequiredArgsConstructor
@Validated
public class AdvertisementController {
    private final CreateAdvertisementCommandHandler createHandler;
    private final UpdateAdvertisementCommandHandler updateHandler;
    private final DeleteAdvertisementCommandHandler deleteHandler;
    private final GetAdvertisementQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@RequestBody CreateAdvertisementRequest request) {
        CreateAdvertisementCommand command = CreateAdvertisementCommand.builder()
                .title(request.getTitle())
                .status(request.getStatus())
                .description(request.getDescription())
                .categoryId(request.getCategoryId())
                .locationId(request.getLocationId())
                .jobType(request.getJobType())
                .recruiterId(request.getRecruiterId())
                .companyId(request.getCompanyId())
                .build();

        Long advertisementId = createHandler.handle(command);

        return ApiResponse.created(advertisementId, "Advertisement created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @RequestBody UpdateAdvertisementRequest request) {
        UpdateAdvertisementCommand command = UpdateAdvertisementCommand.builder()
                .advertisementId(id)
                .title(request.getTitle())
                .status(request.getStatus())
                .description(request.getDescription())
                .categoryId(request.getCategoryId())
                .locationId(request.getLocationId())
                .jobType(request.getJobType())
                .recruiterId(request.getRecruiterId())
                .companyId(request.getCompanyId())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AdvertisementResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(AdvertisementResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Advertisement with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AdvertisementResponse>>> getAll() {
        List<AdvertisementResponse> advertisements = queryHandler.findAll()
                .stream()
                .map(AdvertisementResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(advertisements);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<AdvertisementResponse>>> getByStatus(@PathVariable Boolean status) {
        List<AdvertisementResponse> advertisements = queryHandler.findByStatus(status)
                .stream()
                .map(AdvertisementResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(advertisements);
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<ApiResponse<List<AdvertisementResponse>>> getByRecruiter(@PathVariable Long recruiterId) {
        List<AdvertisementResponse> advertisements = queryHandler.findByRecruiterId(recruiterId)
                .stream()
                .map(AdvertisementResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(advertisements);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<AdvertisementResponse>>> getByCategory(@PathVariable Long categoryId) {
        List<AdvertisementResponse> advertisements = queryHandler.findByCategoryId(categoryId)
                .stream()
                .map(AdvertisementResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(advertisements);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteAdvertisementCommand command = new DeleteAdvertisementCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

