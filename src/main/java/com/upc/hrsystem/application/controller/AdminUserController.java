package com.upc.hrsystem.application.controller;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.enums.Role;
import com.upc.hrsystem.domain.service.AdminUserService;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserRequestDto;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserResponseDto;
import com.upc.hrsystem.infrastructure.mapper.AdminUserMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin/users")
//@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final AdminUserService adminUserService;
    private final AdminUserMapper mapper;

    public AdminUserController(AdminUserService adminUserService, AdminUserMapper mapper) {
        this.adminUserService = adminUserService;
        this.mapper = mapper;
    }

    @GetMapping
    public List<AdminUserResponseDto> findAll() {
        return adminUserService.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    @GetMapping("/{id}")
    public AdminUserResponseDto findById(@PathVariable Long id) {
        AppUser user = adminUserService.findById(id);
        return mapper.toResponseDto(user);
    }

    @PostMapping
    public AdminUserResponseDto create(@RequestBody AdminUserRequestDto request) {
        AppUser user = mapper.toEntity(request);
        // aquí podrías encriptar password en AdminUserServiceImpl si aún no lo haces
        AppUser saved = adminUserService.createUser(user);
        return mapper.toResponseDto(saved);
    }

    @PutMapping("/{id}")
    public AdminUserResponseDto update(@PathVariable Long id,
                                       @RequestBody AdminUserRequestDto request) {
        AppUser existing = adminUserService.findById(id);
        mapper.updateEntityFromDto(request, existing);
        AppUser saved = adminUserService.updateUser(id, existing);
        return mapper.toResponseDto(saved);
    }

    @PatchMapping("/{id}/role")
    public void changeRole(@PathVariable Long id,
                           @RequestParam Role role) {
        adminUserService.changeUserRole(id, role);
    }

    @PatchMapping("/{id}/activate")
    public void activate(@PathVariable Long id) {
        adminUserService.activateUser(id);
    }

    @PatchMapping("/{id}/deactivate")
    public void deactivate(@PathVariable Long id) {
        adminUserService.deactivateUser(id);
    }
}

