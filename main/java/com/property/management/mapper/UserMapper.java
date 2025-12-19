package com.property.management.mapper;

import com.property.management.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {

    User findByUsername(String username);

    User findById(Integer id);

    List<User> findAll();

    List<User> findUsersByRole(@Param("role") int role);

    // 更新用户信息
    void update(User user);

    // 更新用户角色
    void updateRole(@Param("id") int id, @Param("role") int role);

    // 查询所有维修员
    List<User> findRepairmen();

    // ✅ 补上这两个缺失的方法！
    void insert(User user);

    void delete(@Param("id") Integer id);
}