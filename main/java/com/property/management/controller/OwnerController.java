package com.property.management.controller;

import com.property.management.entity.User;
import com.property.management.entity.House;
import com.property.management.entity.Bill;
import com.property.management.entity.RepairOrder;
import com.property.management.mapper.UserMapper;
import com.property.management.mapper.HouseMapper;
import com.property.management.mapper.BillMapper;
import com.property.management.mapper.RepairOrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/owner")
public class OwnerController {

    @Autowired
    private com.property.management.mapper.AnnouncementMapper announcementMapper;
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private HouseMapper houseMapper;

    @Autowired
    private BillMapper billMapper;

    @Autowired
    private RepairOrderMapper repairOrderMapper;

    // 业主首页
    @GetMapping("/index")
    public String index(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());
        model.addAttribute("user", user);
        return "owner/index";
    }

    // 个人信息
    @GetMapping("/profile")
    public String profile(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());
        model.addAttribute("user", user);
        return "owner/profile";
    }

    // 房屋信息
    @GetMapping("/houses")
    public String houses(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());
        List<House> houses = houseMapper.findByOwnerId(user.getId().longValue());
        model.addAttribute("houses", houses);
        return "owner/houses";
    }


    // 账单查询 (终极版：状态 + 类型 + 单号)
    @GetMapping("/bills")
    public String bills(Model model,
                        @RequestParam(value = "status", required = false) Integer status,
                        @RequestParam(value = "billType", required = false) String billType,
                        @RequestParam(value = "billId", required = false) Long billId) { // ✅ 新增参数

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());

        // ✅ 传入 4 个参数
        List<Bill> bills = billMapper.findByOwnerId(user.getId().longValue(), status, billType, billId);

        model.addAttribute("bills", bills);

        // ✅ 回显所有筛选条件
        model.addAttribute("currentStatus", status);
        model.addAttribute("currentType", billType);
        model.addAttribute("currentId", billId); // 回显单号

        return "owner/bills";
    }

    // 提交报修页面
    @GetMapping("/repair/submit")
    public String submitRepair(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());
        List<House> houses = houseMapper.findByOwnerId(user.getId().longValue());
        model.addAttribute("houses", houses);
        return "owner/repair_submit";
    }

    // 提交报修表单处理
    @PostMapping("/repair/submit")
    public String processSubmitRepair(@RequestParam Long houseId,
                                      @RequestParam String title,
                                      @RequestParam String content) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());

        RepairOrder repairOrder = new RepairOrder();
        repairOrder.setUserId(user.getId().longValue());
        repairOrder.setHouseId(houseId);
        repairOrder.setTitle(title);
        repairOrder.setContent(content);
        repairOrder.setStatus(0); // 待处理

        repairOrderMapper.insert(repairOrder);

        return "redirect:/owner/repair/orders";
    }

    // 工单查询
    @GetMapping("/repair/orders")
    public String repairOrders(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());
        List<RepairOrder> orders = repairOrderMapper.findByOwnerId(user.getId().longValue());
        model.addAttribute("orders", orders);
        return "owner/repair_orders";
    }

    // ✅ 新增：业主查看工单详情
    @GetMapping("/repair/order/{id}")
    public String orderDetail(@PathVariable("id") Long id, Model model) {
        // 复用 Mapper 里的 findById 方法
        com.property.management.entity.RepairOrder order = repairOrderMapper.findById(id);
        model.addAttribute("order", order);

        // 指向一个新的、只读的详情页
        return "owner/order_detail";
    }

    // --- 补充缺失的页面映射，防止 404 ---

    // 1. 公告页面 (直接返回页面，暂时不查数据库也行，或者传个空列表)
    @GetMapping("/announcements")
    public String announcements(Model model) {
        // ✅ 关键修改：去数据库查出所有公告，而不是传空列表
        List<com.property.management.entity.Announcement> list = announcementMapper.findAll();
        model.addAttribute("announcements", list);

        return "owner/announcements";
    }

    // 2. 投诉建议 (先返回页面)
    @GetMapping("/complaint")
    public String complaint() {
        return "owner/complaint";
    }

    // 3. 处理投诉提交 (做个样子，重定向回首页，假装提交成功)
    @PostMapping("/complaint")
    public String processComplaint() {
        System.out.println("收到投诉，但暂时不存数据库...");
        return "redirect:/owner/index";
    }

    // 4. 停车位 (返回页面，传空数据)
    @GetMapping("/parking")
    public String parking(Model model) {
        model.addAttribute("parkings", java.util.Collections.emptyList());
        return "owner/parking"; // 只要 resources/templates/owner/parking.html 存在就不会报错
    }


    // ✅ 新增：处理个人信息修改请求
    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String phone,
                                @RequestParam String email,
                                @RequestParam String address) { // 假设也可以改地址
        // 1. 获取当前登录用户 (为了安全，不要完全信赖前端传来的ID，而是用 Security 里的账号去查)
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userMapper.findByUsername(auth.getName());

        // 2. 只更新允许修改的字段 (防止用户篡改用户名或角色)
        user.setPhone(phone);
        user.setEmail(email);
        user.setAddress(address); // 如果你的 User 类有 address 字段

        // 3. 保存回数据库
        userMapper.update(user);

        // 4. 改完跳回个人信息页
        return "redirect:/owner/profile";
    }



}
