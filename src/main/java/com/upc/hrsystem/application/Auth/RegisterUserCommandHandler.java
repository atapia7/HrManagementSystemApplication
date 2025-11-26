package com.upc.hrsystem.application.Auth;

import com.upc.hrsystem.application.Auth.Command.RegisterUserCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class RegisterUserCommandHandler {
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public String handle(RegisterUserCommand cmd) {
        if(appUserRepository.existsByEmail(cmd.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        AppUser appUser = AppUser.createApplicant(
                cmd.getFirstName(),    // firstName
                cmd.getLastName(),     // lastName
                cmd.getGender(),       // gender
                LocalDate.now(),       // birthDate
                cmd.getIdentifier(),   // identificationNumber
                cmd.getEmail(),        // username
                cmd.getPassword(),     // password
                cmd.getEmail(),        // email
                cmd.getPhone(),        // phoneNumber
                "");                   // address

        appUserRepository.save(appUser);

        return "User Registered Successfully";
    }
}
