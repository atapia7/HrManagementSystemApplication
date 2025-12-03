package com.upc.hrsystem.web.mapper;

import com.upc.hrsystem.application.auth.commands.login.LoginUserCommand;
import com.upc.hrsystem.application.auth.commands.login.AuthenticationResult;
import com.upc.hrsystem.application.auth.commands.register.RegisterUserCommand;
import com.upc.hrsystem.web.dto.auth.AuthenticationResponse;
import com.upc.hrsystem.web.dto.auth.LoginRequest;
import com.upc.hrsystem.web.dto.auth.RegisterUserRequest;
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

    RegisterUserCommand toCommand(RegisterUserRequest request);
}
