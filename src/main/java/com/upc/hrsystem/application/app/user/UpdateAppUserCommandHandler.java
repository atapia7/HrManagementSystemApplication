package com.upc.hrsystem.application.app.user;

import com.upc.hrsystem.application.app.user.Command.UpdateAppUserCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateAppUserCommandHandler {
    private final AppUserRepository repository;

    public void handle(UpdateAppUserCommand cmd) {
        AppUser user = repository.findById(cmd.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getUserId()));

        // Actualizar campos básicos
        if (cmd.getFirstName() != null) {
            user.setFirstName(cmd.getFirstName());
        }
        if (cmd.getLastName() != null) {
            user.setLastName(cmd.getLastName());
        }
        if (cmd.getPhoneNumber() != null) {
            user.setPhoneNumber(cmd.getPhoneNumber());
        }
        if (cmd.getGender() != null) {
            user.setGender(cmd.getGender());
        }
        if (cmd.getBirthDate() != null) {
            user.setBirthDate(cmd.getBirthDate());
        }
        if (cmd.getAddress() != null) {
            user.setAddress(cmd.getAddress());
        }
        if (cmd.getIdentificationNumber() != null) {
            user.setIdentificationNumber(cmd.getIdentificationNumber());
        }
        if (cmd.getBio() != null) {
            user.setBio(cmd.getBio());
        }
        if (cmd.getProfilePicturePath() != null) {
            user.setProfilePicturePath(cmd.getProfilePicturePath());
        }

        // Actualizar roles si se proporcionan
        if (cmd.getRoles() != null && !cmd.getRoles().isEmpty()) {
            user.setRoles(cmd.getRoles());
        }

        // Activar/desactivar usuario
        if (cmd.getEnabled() != null) {
            user.setEnabled(cmd.getEnabled());
        }

        user.setUpdatedAt(LocalDateTime.now());
        repository.save(user);
    }
}
