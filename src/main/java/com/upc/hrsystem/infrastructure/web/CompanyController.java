package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.Company.Command.CreateCompanyCommand;
import com.upc.hrsystem.application.Company.Command.DeleteCompanyCommand;
import com.upc.hrsystem.application.Company.Command.UpdateCompanyCommand;
import com.upc.hrsystem.application.Company.CreateCompanyCommandHandler;
import com.upc.hrsystem.application.Company.DeleteCompanyCommandHandler;
import com.upc.hrsystem.application.Company.Query.GetCompanyQueryHandler;
import com.upc.hrsystem.application.Company.UpdateCompanyCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.Company.CompanyResponse;
import com.upc.hrsystem.infrastructure.DTOs.Company.CreateCompanyRequest;
import com.upc.hrsystem.infrastructure.DTOs.Company.UpdateCompanyRequest;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
@Validated
public class CompanyController {
    private final CreateCompanyCommandHandler createHandler;
    private final UpdateCompanyCommandHandler updateHandler;
    private final DeleteCompanyCommandHandler deleteHandler;
    private final GetCompanyQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@RequestBody CreateCompanyRequest request) {
        CreateCompanyCommand command = CreateCompanyCommand.builder()
                .name(request.getName())
                .description(request.getDescription())
                .website(request.getWebsite())
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .address(request.getAddress())
                .industry(request.getIndustry())
                .numberOfEmployees(request.getNumberOfEmployees())
                .status(request.getStatus())
                .logoPath(request.getLogoPath())
                .build();

        Long companyId = createHandler.handle(command);

        return ApiResponse.created(companyId, "Company created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @RequestBody UpdateCompanyRequest request) {
        UpdateCompanyCommand command = UpdateCompanyCommand.builder()
                .companyId(id)
                .name(request.getName())
                .description(request.getDescription())
                .website(request.getWebsite())
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .address(request.getAddress())
                .industry(request.getIndustry())
                .numberOfEmployees(request.getNumberOfEmployees())
                .status(request.getStatus())
                .logoPath(request.getLogoPath())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CompanyResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(CompanyResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Company with id " + id + " not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CompanyResponse>>> getAll() {
        List<CompanyResponse> companies = queryHandler.findAll()
                .stream()
                .map(CompanyResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(companies);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<CompanyResponse>>> getByStatus(@PathVariable Boolean status) {
        List<CompanyResponse> companies = queryHandler.findByStatus(status)
                .stream()
                .map(CompanyResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(companies);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteCompanyCommand command = new DeleteCompanyCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}

