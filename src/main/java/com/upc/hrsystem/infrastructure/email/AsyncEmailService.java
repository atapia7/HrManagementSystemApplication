// Crear un nuevo archivo: AsyncEmailService.java
package com.upc.hrsystem.infrastructure.email;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AsyncEmailService {

    private final ThymeleafEmailService emailService;

    @Async
    public void sendStatusEmailAsync(String email, String firstName, String jobTitle, String status) {
        try {
            emailService.sendStatusEmail(email, firstName, jobTitle, status);
            log.info("Email de cambio de estado enviado a: {}", email);
        } catch (Exception e) {
            log.error("Error enviando email de estado a {}: {}", email, e.getMessage());
        }
    }
}