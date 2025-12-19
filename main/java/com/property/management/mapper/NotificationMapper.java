package com.property.management.mapper;

import com.property.management.entity.Notification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface NotificationMapper {
    // 发送通知
    int insert(Notification notification);
    
    // 根据用户ID查询通知
    List<Notification> findByUserId(@Param("userId") Long userId);
    
    // 查询用户未读通知
    List<Notification> findByUserIdAndIsRead(@Param("userId") Long userId, @Param("isRead") Boolean isRead);
    
    // 统计用户未读通知数量
    long countByUserIdAndIsRead(@Param("userId") Long userId, @Param("isRead") Boolean isRead);
    
    // 根据ID查询通知
    Notification findById(@Param("id") Long id);
    
    // 更新通知
    int update(Notification notification);
}