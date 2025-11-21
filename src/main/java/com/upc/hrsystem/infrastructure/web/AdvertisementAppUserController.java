package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.AdvertisementAppUser.Command.CreateAdvertisementAppUserCommand;
import com.upc.hrsystem.application.AdvertisementAppUser.Command.DeleteAdvertisementAppUserCommand;
import com.upc.hrsystem.application.AdvertisementAppUser.Command.UpdateAdvertisementAppUserCommand;
import com.upc.hrsystem.application.AdvertisementAppUser.CreateAdvertisementAppUserCommandHandler;
import com.upc.hrsystem.application.AdvertisementAppUser.DeleteAdvertisementAppUserCommandHandler;
import com.upc.hrsystem.application.AdvertisementAppUser.Query.GetAdvertisementAppUserQueryHandler;
import com.upc.hrsystem.application.AdvertisementAppUser.UpdateAdvertisementAppUserCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.AdvertisementAppUser.AdvertisementAppUserResponse;
import com.upc.hrsystem.infrastructure.DTOs.AdvertisementAppUser.CreateAdvertisementAppUserRequest;
import com.upc.hrsystem.infrastructure.DTOs.AdvertisementAppUser.UpdateAdvertisementAppUserRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/advertisement-app-users")
@RequiredArgsConstructor
@Validated
public class AdvertisementAppUserController {
    private final CreateAdvertisementAppUserCommandHandler createHandler;
    private final UpdateAdvertisementAppUserCommandHandler updateHandler;
    private final DeleteAdvertisementAppUserCommandHandler deleteHandler;
    private final GetAdvertisementAppUserQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateAdvertisementAppUserRequest request) {
        CreateAdvertisementAppUserCommand command = CreateAdvertisementAppUserCommand.builder()
                .advertisementId(request.getAdvertisementId())
                .appUserId(request.getAppUserId())
                .status(request.getStatus())
                .militaryStatus(request.getMilitaryStatus())
                .endDate(request.getEndDate())
                .workExperience(request.getWorkExperience())
                .cvPath(request.getCvPath())
                .build();

        Long advertisementAppUserId = createHandler.handle(command);

        return ApiResponse.created(advertisementAppUserId, "AdvertisementAppUser created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateAdvertisementAppUserRequest request) {
        UpdateAdvertisementAppUserCommand command = UpdateAdvertisementAppUserCommand.builder()
                .advertisementAppUserId(id)
                .status(request.getStatus())
                .militaryStatus(request.getMilitaryStatus())
                .endDate(request.getEndDate())
                .workExperience(request.getWorkExperience())
                .cvPath(request.getCvPath())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AdvertisementAppUserResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(AdvertisementAppUserResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("AdvertisementAppUser with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AdvertisementAppUserResponse>>> getAll() {
        List<AdvertisementAppUserResponse> applications = queryHandler.findAll()
                .stream()
                .map(AdvertisementAppUserResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(applications);
    }

    @GetMapping("/advertisement/{advertisementId}")
    public ResponseEntity<ApiResponse<List<AdvertisementAppUserResponse>>> getByAdvertisement(@PathVariable Long advertisementId) {
        List<AdvertisementAppUserResponse> applications = queryHandler.findByAdvertisementId(advertisementId)
                .stream()
                .map(AdvertisementAppUserResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(applications);
    }

    @GetMapping("/user/{appUserId}")
    public ResponseEntity<ApiResponse<List<AdvertisementAppUserResponse>>> getByUser(@PathVariable Long appUserId) {
        List<AdvertisementAppUserResponse> applications = queryHandler.findByAppUserId(appUserId)
                .stream()
                .map(AdvertisementAppUserResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(applications);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteAdvertisementAppUserCommand command = new DeleteAdvertisementAppUserCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

