package com.property.management.controller;

import com.property.management.entity.RepairOrder;
import com.property.management.service.RepairOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/repair")
public class RepairController {

    @Autowired
    private RepairOrderService repairOrderService;

    // 首页统计
    @GetMapping("/index")
    public String index(Model model, Principal principal) {
        Long repairmanId = getCurrentUserId(principal); // 登录用户ID
        int pendingCount = repairOrderService.countByStatusAndAssignee(0, repairmanId);
        int inProgressCount = repairOrderService.countByStatusAndAssignee(1, repairmanId);
        int completedCount = repairOrderService.countByStatusAndAssignee(2, repairmanId);

        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("inProgressCount", inProgressCount);
        model.addAttribute("completedCount", completedCount);

        return "repair/index";
    }

    // 工单列表
    @GetMapping("/orders")
    public String orders(Model model, Principal principal, @RequestParam(required = false) Integer status) {
        Long repairmanId = getCurrentUserId(principal);
        List<RepairOrder> orders;

        if (status == null) {
            orders = repairOrderService.findByAssignee(repairmanId);
        } else {
            orders = repairOrderService.findByStatusAndAssignee(status, repairmanId);
        }

        model.addAttribute("orders", orders);
        model.addAttribute("currentStatus", status);
        return "repair/orders";
    }

    // 工单详情
    @GetMapping("/order/{id}")
    public String orderDetail(@PathVariable Long id, Model model) {
        RepairOrder order = repairOrderService.findById(id);
        if (order == null) {
            model.addAttribute("error", "未找到工单或工单信息为空");
            return "repair/error";
        }
        model.addAttribute("order", order);
        return "repair/order_detail";
    }

    // 处理工单
    @PostMapping("/order/process/{id}")
    public String processOrder(@PathVariable Long id,
                               @RequestParam Integer status,
                               @RequestParam String comments) {
        RepairOrder order = repairOrderService.findById(id);
        if (order != null) {
            order.setStatus(status);
            order.setComments(comments);
            repairOrderService.update(order);
        }
        return "redirect:/repair/orders";
    }

    @GetMapping("/profile")
    public String profile() {
        return "repair/profile";
    }

    // 这里模拟获取当前登录用户ID，你可以改成从 SecurityContext 或 Principal 获取
    private Long getCurrentUserId(Principal principal) {
        // 假设用户名就是ID，这里需要你结合实际登录信息
        // 如果你的 UserService 可以通过用户名查到 User 对象，就返回 user.getId();
        return 4L;
    }
}
