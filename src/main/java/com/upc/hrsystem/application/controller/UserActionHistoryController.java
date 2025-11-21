package com.upc.hrsystem.application.controller;

import com.upc.hrsystem.domain.service.UserActionHistoryService;
import com.upc.hrsystem.infrastructure.DTOs.admin.UserActionHistoryResponseDto;
import com.upc.hrsystem.infrastructure.mapper.UserActionHistoryMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/user-actions")
public class UserActionHistoryController {

    private final UserActionHistoryService userActionHistoryService;
    private final UserActionHistoryMapper mapper;

    public UserActionHistoryController(UserActionHistoryService userActionHistoryService,
                                       UserActionHistoryMapper mapper) {
        this.userActionHistoryService = userActionHistoryService;
        this.mapper = mapper;
    }

    // Historial global (todas las acciones)
    @GetMapping
    public List<UserActionHistoryResponseDto> findAll() {
        return userActionHistoryService.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    // Historial por usuario
    @GetMapping("/by-user/{userId}")
    public List<UserActionHistoryResponseDto> findByUser(@PathVariable Long userId) {
        return userActionHistoryService.findByUserId(userId)
                .stream()
                .map(mapper::toDto)
                .toList();
    }
}
