package com.upc.hrsystem.application.Notification;

import com.upc.hrsystem.application.Notification.Command.DeleteNotificationCommand;
import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteNotificationCommandHandler {
    private final NotificationRepository repository;

    public void handle(DeleteNotificationCommand cmd) {
        Notification notification = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        repository.deleteById(cmd.getId());
    }
}

