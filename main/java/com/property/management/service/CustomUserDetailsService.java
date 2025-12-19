package com.property.management.service;

import com.property.management.entity.User;
import com.property.management.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        List<GrantedAuthority> authorities = new ArrayList<>();

        // 用你 User 类的字段：role
        int roleId = user.getRole();  // ★ 已修正：用 getRole()

        String roleName;
        switch (roleId) {
            case 1 -> roleName = "OWNER";
            case 2 -> roleName = "PROPERTY";
            case 3 -> roleName = "FINANCE";
            case 4 -> roleName = "REPAIR";
            default -> roleName = "UNKNOWN";
        }

        authorities.add(new SimpleGrantedAuthority("ROLE_" + roleName));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.getStatus() == 1, // 1 启用，0 禁用
                true,
                true,
                true,
                authorities
        );
    }
}
