package com.upc.hrsystem.domain.repository;

import com.upc.hrsystem.domain.entity.Notification;
import com.upc.hrsystem.domain.enums.NotificationType;
import com.upc.hrsystem.infrastructure.DTOs.Notification.NotificationFilter;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository {
    Notification save(Notification notification);
    Optional<Notification> findById(Long id);
    List<Notification> findAll(NotificationFilter notification);
    void deleteById(Long id);
    boolean existsById(Long id);
    List<Notification> findByUserId(Long userId);
    List<Notification> findByIsRead(Boolean isRead);
    List<Notification> findByNotificationType(NotificationType notificationType);
    List<Notification> findUnreadByUserId(Long userId);
}
