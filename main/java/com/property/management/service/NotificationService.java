package com.property.management.service;

import com.property.management.entity.Notification;

import java.util.List;

public interface NotificationService {
    void sendNotification(Long userId, String content, String type);
    List<Notification> getUserNotifications(Long userId);
    List<Notification> getUnreadNotifications(Long userId);
    long getUnreadCount(Long userId);
    void markAsRead(Long notificationId);
    void markAllAsRead(Long userId);
}
