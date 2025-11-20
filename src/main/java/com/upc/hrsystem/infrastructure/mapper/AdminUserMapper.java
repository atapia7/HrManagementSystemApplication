package com.upc.hrsystem.infrastructure.mapper;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserRequestDto;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserResponseDto;
import org.mapstruct.*;

import java.time.LocalDateTime;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true)
)
public interface AdminUserMapper {

    //@Mapping(target = "id", ignore = true)
    @Mapping(target = "createAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "updateAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "status", constant = "true")
    @Mapping(target = "profilePicturePath", ignore = true)
    @Mapping(target = "academicInfos", ignore = true)
    @Mapping(target = "workExperiences", ignore = true)
    @Mapping(target = "advertisementAppUsers", ignore = true)
    @Mapping(target = "assignedAdvertisements", ignore = true)
    AppUser toEntity(AdminUserRequestDto dto);

    @Mapping(target = "fullName", expression = "java(user.getFullName())")
    AdminUserResponseDto toResponseDto(AppUser user);

    // Para actualizar sin pisar nulos
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    //@Mapping(target = "Id", ignore = true)
    @Mapping(target = "createAt", ignore = true)
    @Mapping(target = "profilePicturePath", ignore = true)
    @Mapping(target = "academicInfos", ignore = true)
    @Mapping(target = "workExperiences", ignore = true)
    @Mapping(target = "advertisementAppUsers", ignore = true)
    @Mapping(target = "assignedAdvertisements", ignore = true)
    void updateEntityFromDto(AdminUserRequestDto dto, @MappingTarget AppUser user);
}
