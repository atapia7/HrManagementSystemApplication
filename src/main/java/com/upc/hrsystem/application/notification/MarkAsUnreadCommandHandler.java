package com.upc.hrsystem.application.notification;

import com.upc.hrsystem.application.notification.Command.MarkAsUnreadCommand;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarkAsUnreadCommandHandler {

    private final NotificationRepository notificationRepository;

    @Transactional
    public Notification handle(MarkAsUnreadCommand command) {
        Notification notification = notificationRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Notification with id " + command.getId() + " not found"));

        notification.markAsUnread();

        return notificationRepository.save(notification);
    }
}
