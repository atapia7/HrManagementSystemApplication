package com.upc.hrsystem.infrastructure.mapper;

import com.upc.hrsystem.domain.entity.UserActionHistory;
import com.upc.hrsystem.infrastructure.DTOs.admin.UserActionHistoryResponseDto;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true)
)
public interface UserActionHistoryMapper {

    //@Mapping(target = "id", source = "id")
    @Mapping(target = "userId", source = "user.id")          // AppUser -> id
    @Mapping(target = "username", source = "user.username")  // AppUser -> username
    UserActionHistoryResponseDto toDto(UserActionHistory entity);
}
