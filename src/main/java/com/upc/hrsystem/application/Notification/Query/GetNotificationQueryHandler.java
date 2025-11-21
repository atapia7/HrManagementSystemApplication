package com.upc.hrsystem.application.Notification.Query;

import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetNotificationQueryHandler {
    private final NotificationRepository repository;

    public Optional<Notification> findById(Long id) {
        return repository.findById(id);
    }

    public List<Notification> findAll() {
        return repository.findAll();
    }

    public List<Notification> findByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    public List<Notification> findByIsRead(Boolean isRead) {
        return repository.findByIsRead(isRead);
    }

    public List<Notification> findByNotificationType(com.upc.hrsystem.domain.enums.NotificationType notificationType) {
        return repository.findByNotificationType(notificationType);
    }
}

