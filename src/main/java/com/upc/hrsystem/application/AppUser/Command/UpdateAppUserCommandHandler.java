package com.upc.hrsystem.application.AppUser.Command;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateAppUserCommandHandler {

    @Autowired
    private final AppUserRepository repository;

    public void handle(UpdateAppUserCommand cmd) {
        AppUser user = repository.findById(cmd.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.updatePersonalInfo(
                cmd.getFirstName(),
                cmd.getLastName(),
                cmd.getGender(),
                cmd.getBirthDate(),
                cmd.getIdentificationNumber()
        );

        user.updateContactInfo(
                cmd.getEmail(),
                cmd.getPhoneNumber(),
                cmd.getAddress()
        );

        repository.save(user);
    }
}
