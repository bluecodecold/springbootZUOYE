package com.property.management.service.impl;

import com.property.management.entity.Notification;
import com.property.management.mapper.NotificationMapper;
import com.property.management.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {
    @Autowired
    private NotificationMapper notificationMapper;

    @Override
    public void sendNotification(Long userId, String content, String type) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setContent(content);
        // 设置标题为空
        notification.setTitle("");
        notificationMapper.insert(notification);
    }

    @Override
    public List<Notification> getUserNotifications(Long userId) {
        return notificationMapper.findByUserId(userId);
    }

    @Override
    public List<Notification> getUnreadNotifications(Long userId) {
        return notificationMapper.findByUserIdAndIsRead(userId, false);
    }

    @Override
    public long getUnreadCount(Long userId) {
        return notificationMapper.countByUserIdAndIsRead(userId, false);
    }

    @Override
    public void markAsRead(Long notificationId) {
        Notification notification = notificationMapper.findById(notificationId);
        if (notification != null) {
            notification.setIsRead(true);
            notificationMapper.update(notification);
        }
    }

    @Override
    public void markAllAsRead(Long userId) {
        List<Notification> notifications = notificationMapper.findByUserIdAndIsRead(userId, false);
        notifications.forEach(notification -> notification.setIsRead(true));
        notifications.forEach(notificationMapper::update);
    }
}
