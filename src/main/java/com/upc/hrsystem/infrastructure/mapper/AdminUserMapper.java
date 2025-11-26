package com.upc.hrsystem.infrastructure.mapper;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserRequestDto;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserResponseDto;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true)
)
public interface AdminUserMapper {

    // 👉 MapStruct mapea por nombre: NO forzamos createdAt/updatedAt/enabled aquí
    AppUser toEntity(AdminUserRequestDto dto);

    AdminUserResponseDto toResponseDto(AppUser user);

    // 👉 Update sin sobreescribir campos con null en el DTO
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(AdminUserRequestDto dto, @MappingTarget AppUser user);
}
