package com.property.management.service.impl;

import com.property.management.entity.User;
import com.property.management.mapper.UserMapper;
import com.property.management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public User findById(Long id) {
        return userMapper.findById(id.intValue());
    }

    @Override
    public List<User> findUsersByRole(int role) {
        return userMapper.findUsersByRole(role);
    }

    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    public void update(User user) {
        userMapper.update(user);
    }

    @Override
    public void updateUserRole(Long id, int role) {
        userMapper.updateRole(id.intValue(), role);
    }



    @Override
    public void save(User user) {
        // 如果没有设置密码，给个默认密码 123456
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword("123456");
        }
        userMapper.insert(user); // 需在 Mapper 接口定义 insert
    }

    @Override
    public void delete(Integer id) {
        userMapper.delete(id); // 需在 Mapper 接口定义 delete
    }
}
