package com.property.management.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping("/index")
    public String index(Model model) {
        // 获取当前登录用户
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        // 根据用户角色跳转到不同的首页
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_owner"))) {
            return "redirect:/owner/index";
        } else if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_property"))) {
            return "redirect:/property/index";
        } else if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_finance"))) {
            return "redirect:/finance/index";
        } else if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_repair"))) {
            return "redirect:/repair/index";
        }
        
        model.addAttribute("username", username);
        return "index";
    }
}