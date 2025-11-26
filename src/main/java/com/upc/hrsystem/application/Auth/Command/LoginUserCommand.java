package com.upc.hrsystem.application.Auth.Command;

import lombok.Value;
@Value
public class LoginUserCommand {
    String email;
    String password;
}