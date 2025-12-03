package com.upc.hrsystem.application.notification;

import com.upc.hrsystem.application.notification.Command.CreateNotificationCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateNotificationCommandHandler {

    private final NotificationRepository notificationRepository;
    private final AppUserRepository appUserRepository;

    @Transactional
    public Notification handle(CreateNotificationCommand command) {
        // Validar que exista el usuario
        AppUser user = appUserRepository.findById(command.getUserId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "User with id " + command.getUserId() + " not found"));

        // Crear la notificación usando el método factory
        Notification notification = Notification.create(
                user,
                command.getSubject(),
                command.getMessage(),
                command.getNotificationType(),
                command.getSentDate(),
                command.isEmailSent(),
                command.getRelatedEntityId(),
                command.getRelatedEntityType()
        );

        return notificationRepository.save(notification);
    }
}
