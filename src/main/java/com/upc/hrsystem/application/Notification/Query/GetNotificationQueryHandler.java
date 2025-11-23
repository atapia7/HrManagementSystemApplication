package com.upc.hrsystem.application.Notification.Query;

import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.enums.NotificationType;
import com.upc.hrsystem.domain.repository.NotificationRepository;
import com.upc.hrsystem.infrastructure.DTOs.Notification.NotificationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetNotificationQueryHandler {

    private final NotificationRepository notificationRepository;

    public Optional<Notification> findById(Long id) {
        return notificationRepository.findById(id);
    }

    public List<Notification> findByUserId(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    public List<Notification> findByNotificationType(NotificationType notificationType) {
        return notificationRepository.findByNotificationType(notificationType);
    }

    public List<Notification> findByIsRead(Boolean isRead) {
        return notificationRepository.findByIsRead(isRead);
    }

    public List<Notification> findAll(NotificationFilter filter) {
        return notificationRepository.findAll(filter);
    }
    public List<Notification> findUnreadByUserId(Long userId) {
        return notificationRepository.findUnreadByUserId(userId);
    }
}
