package com.property.management.controller;

import com.property.management.entity.Notification;
import com.property.management.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/notifications")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    @GetMapping("/user")
    public String getUserNotifications(Model model) {
        // 从会话中获取当前用户ID
        Long userId = 1L; // 临时模拟
        List<Notification> notifications = notificationService.getUserNotifications(userId);
        model.addAttribute("notifications", notifications);
        return "notifications/list";
    }

    @GetMapping("/mark/{id}")
    public String markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return "redirect:/notifications/user";
    }

    @GetMapping("/markAll")
    public String markAllAsRead() {
        Long userId = 1L; // 临时模拟
        notificationService.markAllAsRead(userId);
        return "redirect:/notifications/user";
    }
}
