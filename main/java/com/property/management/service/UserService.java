package com.property.management.service;

import com.property.management.entity.User;
import java.util.List;

public interface UserService {

    // 新增
    void save(User user);
    void delete(Integer id);
    User findByUsername(String username);
    User findById(Long id);
    List<User> findUsersByRole(int role);
    List<User> findAll();
    void update(User user);
    void updateUserRole(Long id, int role);
}
