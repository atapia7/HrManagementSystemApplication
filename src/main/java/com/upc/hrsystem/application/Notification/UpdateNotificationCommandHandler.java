package com.upc.hrsystem.application.Notification;

import com.upc.hrsystem.application.Notification.Command.UpdateNotificationCommand;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateNotificationCommandHandler {
    private final NotificationRepository repository;

    public void handle(UpdateNotificationCommand cmd) {
        Notification notification = repository.findById(cmd.getNotificationId())
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        notification.update(
                cmd.getSubject(),
                cmd.getMessage(),
                cmd.getNotificationType(),
                cmd.getIsEmailSent(),
                cmd.getIsRead(),
                cmd.getRelatedEntityId(),
                cmd.getRelatedEntityType()
        );

        repository.save(notification);
    }
}

