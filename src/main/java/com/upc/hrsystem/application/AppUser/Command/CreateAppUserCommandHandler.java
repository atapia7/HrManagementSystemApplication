package com.upc.hrsystem.application.AppUser.Command;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.service.AppUserDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateAppUserCommandHandler {
    private final AppUserRepository repository;
    private final AppUserDomainService domainService;

    public Long handle(CreateAppUserCommand cmd) {
        // Validaciones de dominio
        domainService.validateUniqueness(cmd.getEmail(), cmd.getUsername());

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
                cmd.getAddress()
        );

        repository.save(user);
        return user.getId();
    }
}
