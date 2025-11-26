package com.upc.hrsystem.application.Notification;

import com.upc.hrsystem.application.Notification.Command.DeleteNotificationCommand;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteNotificationCommandHandler {

    private final NotificationRepository notificationRepository;

    @Transactional
    public void handle(DeleteNotificationCommand command) {
        val exist = notificationRepository.findById(command.getId());
        if (exist.isPresent()) {
            throw new IllegalArgumentException(
                    "Notification with id " + command.getId() + " not found");
        }
        notificationRepository.deleteById(command.getId());
    }
}
