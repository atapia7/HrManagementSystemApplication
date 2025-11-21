package com.upc.hrsystem.application.Notification;

import com.upc.hrsystem.application.Notification.Command.CreateNotificationCommand;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateNotificationCommandHandler {
    private final NotificationRepository repository;
    private final AppUserRepository appUserRepository;

    public Long handle(CreateNotificationCommand cmd) {
        AppUser user = appUserRepository.findById(cmd.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getUserId()));

        Notification notification = Notification.create(
                user,
                cmd.getSubject(),
                cmd.getMessage(),
                cmd.getNotificationType(),
                cmd.getSentDate(),
                cmd.getIsEmailSent(),
                cmd.getRelatedEntityId(),
                cmd.getRelatedEntityType()
        );

        repository.save(notification);

        return notification.getId();
    }
}

