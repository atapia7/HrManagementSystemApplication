package com.upc.hrsystem.infrastructure.mapper;

import com.upc.hrsystem.domain.entity.InstitutionalInfo;
import com.upc.hrsystem.infrastructure.DTOs.institutional.InstitutionalInfoRequestDto;
import com.upc.hrsystem.infrastructure.DTOs.institutional.InstitutionalInfoResponseDto;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true)
)
public interface InstitutionalInfoMapper {

    // Entity -> Response DTO
    InstitutionalInfoResponseDto toResponseDto(InstitutionalInfo entity);

    // Actualizar entity existente con datos del request (sin pisar nulos)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(InstitutionalInfoRequestDto dto,
                             @MappingTarget InstitutionalInfo entity);
}
