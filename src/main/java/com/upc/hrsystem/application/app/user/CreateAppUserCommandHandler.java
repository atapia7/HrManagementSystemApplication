package com.upc.hrsystem.application.app.user;

import com.upc.hrsystem.application.app.user.Command.CreateAppUserCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateAppUserCommandHandler {
    private final AppUserRepository repository;

    public Long handle(CreateAppUserCommand cmd) {
        // Validar que no exista un usuario con el mismo email
        if (repository.existsByEmail(cmd.getEmail())) {
            throw new IllegalArgumentException("User with email '" + cmd.getEmail() + "' already exists");
        }

        // Validar que no exista un usuario con el mismo username
        if (repository.existsByUsername(cmd.getUsername())) {
            throw new IllegalArgumentException("User with username '" + cmd.getUsername() + "' already exists");
        }

        AppUser user = AppUser.create(
                cmd.getFirstName(),
                cmd.getLastName(),
                cmd.getGender(),
                cmd.getBirthDate(),
                cmd.getIdentificationNumber(),
                cmd.getUsername(),
                cmd.getPassword(),
                cmd.getEmail(),
                cmd.getPhoneNumber(),
                cmd.getAddress(),
                cmd.getRoles()
        );

        if (cmd.getBio() != null) {
            user.setBio(cmd.getBio());
        }

        repository.save(user);

        return user.getId();
    }
}
