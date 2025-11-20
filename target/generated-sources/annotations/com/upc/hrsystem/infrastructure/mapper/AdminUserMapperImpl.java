package com.upc.hrsystem.infrastructure.mapper;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserRequestDto;
import com.upc.hrsystem.infrastructure.DTOs.admin.AdminUserResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-20T08:42:05-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.2 (Oracle Corporation)"
)
@Component
public class AdminUserMapperImpl implements AdminUserMapper {

    @Override
    public AppUser toEntity(AdminUserRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        AppUser appUser = new AppUser();

        appUser.setFirstName( dto.getFirstName() );
        appUser.setLastName( dto.getLastName() );
        appUser.setUsername( dto.getUsername() );
        appUser.setPassword( dto.getPassword() );
        appUser.setPhoneNumber( dto.getPhoneNumber() );
        appUser.setGender( dto.getGender() );
        appUser.setEmail( dto.getEmail() );
        appUser.setAddress( dto.getAddress() );
        appUser.setIdentificationNumber( dto.getIdentificationNumber() );
        appUser.setRole( dto.getRole() );

        appUser.setCreateAt( java.time.LocalDateTime.now() );
        appUser.setUpdateAt( java.time.LocalDateTime.now() );
        appUser.setStatus( true );

        return appUser;
    }

    @Override
    public AdminUserResponseDto toResponseDto(AppUser user) {
        if ( user == null ) {
            return null;
        }

        AdminUserResponseDto adminUserResponseDto = new AdminUserResponseDto();

        adminUserResponseDto.setId( user.getId() );
        adminUserResponseDto.setFirstName( user.getFirstName() );
        adminUserResponseDto.setLastName( user.getLastName() );
        adminUserResponseDto.setEmail( user.getEmail() );
        adminUserResponseDto.setUsername( user.getUsername() );
        adminUserResponseDto.setPhoneNumber( user.getPhoneNumber() );
        adminUserResponseDto.setGender( user.getGender() );
        adminUserResponseDto.setRole( user.getRole() );
        adminUserResponseDto.setStatus( user.getstatus() );
        adminUserResponseDto.setCreateAt( user.getCreateAt() );
        adminUserResponseDto.setUpdateAt( user.getUpdateAt() );

        adminUserResponseDto.setFullName( user.getFullName() );

        return adminUserResponseDto;
    }

    @Override
    public void updateEntityFromDto(AdminUserRequestDto dto, AppUser user) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getFirstName() != null ) {
            user.setFirstName( dto.getFirstName() );
        }
        if ( dto.getLastName() != null ) {
            user.setLastName( dto.getLastName() );
        }
        if ( dto.getUsername() != null ) {
            user.setUsername( dto.getUsername() );
        }
        if ( dto.getPassword() != null ) {
            user.setPassword( dto.getPassword() );
        }
        if ( dto.getPhoneNumber() != null ) {
            user.setPhoneNumber( dto.getPhoneNumber() );
        }
        if ( dto.getGender() != null ) {
            user.setGender( dto.getGender() );
        }
        if ( dto.getEmail() != null ) {
            user.setEmail( dto.getEmail() );
        }
        if ( dto.getAddress() != null ) {
            user.setAddress( dto.getAddress() );
        }
        if ( dto.getIdentificationNumber() != null ) {
            user.setIdentificationNumber( dto.getIdentificationNumber() );
        }
        if ( dto.getRole() != null ) {
            user.setRole( dto.getRole() );
        }
    }
}
