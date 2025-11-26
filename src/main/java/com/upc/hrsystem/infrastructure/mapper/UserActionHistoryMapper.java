package com.upc.hrsystem.infrastructure.mapper;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.infrastructure.DTOs.admin.UserActionHistoryResponseDto;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true)
)
public interface UserActionHistoryMapper {

    // 🔹 MapStruct mapea lo que pueda por nombre. userId y username los seteamos a mano.
    UserActionHistoryResponseDto toDtoBase(UserActionHistory entity);

    // 👉 Método default que completa userId y username
    default UserActionHistoryResponseDto toDto(UserActionHistory entity) {
        UserActionHistoryResponseDto dto = toDtoBase(entity);

        if (entity != null && entity.getUser() != null) {
            dto.setUserId(entity.getUser().getId());
            dto.setUsername(entity.getUser().getUsername());
        }

        return dto;
    }
}
