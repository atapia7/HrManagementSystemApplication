package com.upc.hrsystem.application.controller;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;
import com.upc.hrsystem.domain.service.InstitutionalInfoService;
import com.upc.hrsystem.infrastructure.DTOs.institutional.InstitutionalInfoRequestDto;
import com.upc.hrsystem.infrastructure.DTOs.institutional.InstitutionalInfoResponseDto;
import com.upc.hrsystem.infrastructure.mapper.InstitutionalInfoMapper;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin/institutional-info")
public class InstitutionalInfoController {

    private final InstitutionalInfoService service;
    private final InstitutionalInfoMapper mapper;

    public InstitutionalInfoController(InstitutionalInfoService service,
                                       InstitutionalInfoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    // Obtener configuración institucional actual
    @GetMapping
    public InstitutionalInfoResponseDto getCurrent() {
        InstitutionalInfo info = service.getCurrent();
        return mapper.toResponseDto(info);
    }

    // Actualizar configuración institucional
    @PutMapping
    public InstitutionalInfoResponseDto update(@RequestBody InstitutionalInfoRequestDto dto) {
        InstitutionalInfo current = service.getCurrent();
        mapper.updateEntityFromDto(dto, current);
        InstitutionalInfo updated = service.update(current);
        return mapper.toResponseDto(updated);
    }
}
