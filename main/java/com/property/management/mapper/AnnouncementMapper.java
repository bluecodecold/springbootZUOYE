package com.property.management.mapper;

import com.property.management.entity.Announcement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AnnouncementMapper {

    // 原有的
    List<Announcement> findAll();
    int insert(Announcement announcement);

    // 🔴 补上这三个缺失的方法，Controller 就不会报错了
    Announcement findById(@Param("id") Long id);

    int update(Announcement announcement);

    int delete(@Param("id") Long id);
}