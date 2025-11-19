package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Location.Command.CreateLocationCommand;
import com.upc.hrsystem.application.Location.Command.DeleteLocationCommand;
import com.upc.hrsystem.application.Location.Command.UpdateLocationCommand;
import com.upc.hrsystem.application.Location.CreateLocationCommandHandler;
import com.upc.hrsystem.application.Location.DeleteLocationCommandHandler;
import com.upc.hrsystem.application.Location.Query.GetLocationQueryHandler;
import com.upc.hrsystem.application.Location.UpdateLocationCommandHandler;
import com.upc.hrsystem.domain.repository.LocationRepository;
import com.upc.hrsystem.infrastructure.DTOs.Location.LocationResponse;
import com.upc.hrsystem.infrastructure.DTOs.Location.CreateLocationRequest;
import com.upc.hrsystem.infrastructure.DTOs.Location.UpdateLocationRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
@Validated
public class LocationController {
    private final CreateLocationCommandHandler createHandler;
    private final UpdateLocationCommandHandler updateHandler;
    private final DeleteLocationCommandHandler deleteHandler;
    private final GetLocationQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateLocationRequest request) {
        CreateLocationCommand command = CreateLocationCommand.builder()
                .city(request.getCity())
                .country(request.getCountry())
                .state(request.getState())
                .address(request.getAddress())
                .postalCode(request.getPostalCode())
                .build();

        Long locationId = createHandler.handle(command);

        return ApiResponse.created(locationId,"Location created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateLocationRequest request) {
        UpdateLocationCommand command = UpdateLocationCommand.builder()
                .locationId(id)
                .city(request.getCity())
                .country(request.getCountry())
                .state(request.getState())
                .address(request.getAddress())
                .postalCode(request.getPostalCode())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LocationResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(LocationResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Location with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<LocationResponse>>> getAll() {
        List<LocationResponse> locations = queryHandler.findAll()
                .stream()
                .map(LocationResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(locations);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {

        DeleteLocationCommand command = new DeleteLocationCommand(id);

        deleteHandler.handle(command);

        return ApiResponse.noContent();
    }
}
