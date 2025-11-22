package com.upc.hrsystem.infrastructure.web;

import com.upc.hrsystem.application.HiringTeam.AddMemberCommandHandler;
import com.upc.hrsystem.application.HiringTeam.Command.*;
import com.upc.hrsystem.application.HiringTeam.CreateHiringTeamCommandHandler;
import com.upc.hrsystem.application.HiringTeam.DeleteHiringTeamCommandHandler;
import com.upc.hrsystem.application.HiringTeam.Query.GetHiringTeamQueryHandler;
import com.upc.hrsystem.application.HiringTeam.RemoveMemberCommandHandler;
import com.upc.hrsystem.application.HiringTeam.UpdateHiringTeamCommandHandler;
import com.upc.hrsystem.infrastructure.DTOs.HiringTeam.*;
import com.upc.hrsystem.infrastructure.config.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hiring-teams")
@RequiredArgsConstructor
@Validated
public class HiringTeamController {
    private final CreateHiringTeamCommandHandler createHandler;
    private final UpdateHiringTeamCommandHandler updateHandler;
    private final DeleteHiringTeamCommandHandler deleteHandler;
    private final AddMemberCommandHandler addMemberHandler;
    private final RemoveMemberCommandHandler removeMemberHandler;
    private final GetHiringTeamQueryHandler queryHandler;

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> create(@Valid @RequestBody CreateHiringTeamRequest request) {
        CreateHiringTeamCommand command = CreateHiringTeamCommand.builder()
                .name(request.getName())
                .description(request.getDescription())
                .companyId(request.getCompanyId())
                .teamLeadId(request.getTeamLeadId())
                .maxMembers(request.getMaxMembers())
                .contactEmail(request.getContactEmail())
                .createdById(request.getCreatedById())
                .memberIds(request.getMemberIds())
                .build();

        Long teamId = createHandler.handle(command);

        return ApiResponse.created(teamId, "Hiring team created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(@PathVariable Long id, @Valid @RequestBody UpdateHiringTeamRequest request) {
        UpdateHiringTeamCommand command = UpdateHiringTeamCommand.builder()
                .teamId(id)
                .name(request.getName())
                .description(request.getDescription())
                .maxMembers(request.getMaxMembers())
                .contactEmail(request.getContactEmail())
                .teamLeadId(request.getTeamLeadId())
                .isActive(request.getIsActive())
                .build();

        updateHandler.handle(command);

        return ApiResponse.noContent();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<HiringTeamResponse>> getById(@PathVariable Long id) {
        return queryHandler.findById(id)
                .map(HiringTeamResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Hiring team with id " + id + " not found"));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<HiringTeamResponse>> getByName(@PathVariable String name) {
        return queryHandler.findByName(name)
                .map(HiringTeamResponse::from)
                .map(ApiResponse::ok)
                .orElse(ApiResponse.notFound("Hiring team with name " + name + " not found"));
    }

    @GetMapping("/active/{isActive}")
    public ResponseEntity<ApiResponse<List<HiringTeamResponse>>> getByActive(@PathVariable boolean isActive) {
        List<HiringTeamResponse> teams = queryHandler.findByIsActive(isActive)
                .stream()
                .map(HiringTeamResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(teams);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<HiringTeamResponse>>> getAll(@ModelAttribute HiringTeamFilter filter) {
        List<HiringTeamResponse> teams = queryHandler.findAll(filter)
                .stream()
                .map(HiringTeamResponse::from)
                .collect(Collectors.toList());
        return ApiResponse.ok(teams);
    }

    @PostMapping("/{id}/members")
    public ResponseEntity<ApiResponse<Void>> addMember(@PathVariable Long id, @Valid @RequestBody MemberRequest request) {
        AddMemberCommand command = new AddMemberCommand(id, request.getUserId());
        addMemberHandler.handle(command);
        return ApiResponse.ok("Member added successfully");
    }

    @DeleteMapping("/{id}/members/{userId}")
    public ResponseEntity<ApiResponse<Void>> removeMember(@PathVariable Long id, @PathVariable Long userId) {
        RemoveMemberCommand command = new RemoveMemberCommand(id, userId);
        removeMemberHandler.handle(command);
        return ApiResponse.ok("Member removed successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        DeleteHiringTeamCommand command = new DeleteHiringTeamCommand(id);
        deleteHandler.handle(command);
        return ApiResponse.noContent();
    }
}
