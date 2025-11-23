package com.upc.hrsystem.application.Notification;

import com.upc.hrsystem.application.Notification.Command.UpdateNotificationCommand;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateNotificationCommandHandler {

    private final NotificationRepository notificationRepository;

    @Transactional
    public Notification handle(UpdateNotificationCommand command) {
        Notification notification = notificationRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Notification with id " + command.getId() + " not found"));

        notification.update(
                command.getSubject(),
                command.getMessage(),
                command.getNotificationType(),
                command.isEmailSent(),
                command.getRelatedEntityId(),
                command.getRelatedEntityType()
        );

        return notificationRepository.save(notification);
    }
}
