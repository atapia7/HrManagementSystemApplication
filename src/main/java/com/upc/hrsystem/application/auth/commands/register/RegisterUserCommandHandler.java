package com.upc.hrsystem.application.auth.commands.register;

import com.upc.hrsystem.application.auth.commands.login.AuthenticationResult;
import com.upc.hrsystem.application.auth.commands.login.LoginUserCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import io.github.jkratz55.mediator.core.RequestHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class RegisterUserCommandHandler implements RequestHandler<RegisterUserCommand, String> {
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String handle(RegisterUserCommand cmd) {
        if(appUserRepository.existsByEmail(cmd.email())) {
            throw new IllegalArgumentException("Email already exists");
        }
        AppUser appUser = AppUser.createApplicant(
                cmd.firstName(),    // firstName
                cmd.lastName(),     // lastName
                cmd.gender(),       // gender
                LocalDate.now(),       // birthDate
                cmd.identifier(),   // identificationNumber
                cmd.email(),        // username
                cmd.password(),     // password
                cmd.email(),        // email
                cmd.phone(),        // phoneNumber
                "");                   // address

        appUserRepository.save(appUser);

        return "User Registered Successfully";
    }
}
