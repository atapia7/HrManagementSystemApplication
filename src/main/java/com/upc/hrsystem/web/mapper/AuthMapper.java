package com.upc.hrsystem.web.mapper;

import com.upc.hrsystem.application.Auth.Command.LoginUserCommand;
import com.upc.hrsystem.application.Auth.Common.AuthenticationResult;
import com.upc.hrsystem.web.dto.Auth.AuthenticationResponse;
import com.upc.hrsystem.web.dto.Auth.LoginRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    // Mapear LoginRequest → LoginUserCommand (record → record)
    @Mapping(source = "username", target = "email")
    LoginUserCommand toCommand(LoginRequest request);

    // Mapear AuthenticationResult → AuthenticationResponse
    @Mapping(target = "type", constant = "Bearer")
    AuthenticationResponse toResponse(AuthenticationResult result);
}
