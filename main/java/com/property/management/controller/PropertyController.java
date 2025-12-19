package com.property.management.controller;

import com.property.management.entity.User;
import com.property.management.entity.House;
import com.property.management.entity.RepairOrder;
import com.property.management.service.UserService;
import com.property.management.service.HouseService;
import com.property.management.service.RepairOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.property.management.entity.Announcement;
import com.property.management.mapper.AnnouncementMapper;
import java.security.Principal;
import java.util.List;


 // 👈 注入 Mapper
@Controller
@RequestMapping("/property")
public class PropertyController {

    @Autowired
    private UserService userService;

    @Autowired
    private HouseService houseService;

    @Autowired
    private RepairOrderService repairOrderService;

    @GetMapping("/index")
    public String index(Model model, Principal principal) {
        User currentUser = userService.findByUsername(principal.getName());
        model.addAttribute("user", currentUser);
        return "property/index";
    }

     @GetMapping("/users")
     public String users(Model model) {
         // ✅ 改为查所有用户，这样你能看到新添加的维修工、财务等
         List<User> users = userService.findAll();
         model.addAttribute("users", users);
         return "property/users";
     }

    @GetMapping("/houses")
    public String houses(Model model) {
        List<House> houses = houseService.findAll();
        model.addAttribute("houses", houses);
        return "property/houses";
    }

     // 1. 修改：跳转添加页面
     @GetMapping("/houses/add")
     public String showAddHouseForm(Model model) {
         model.addAttribute("house", new House());

         // ✅ 新增：查出所有业主 (Role=1)，传给前端
         model.addAttribute("owners", userService.findUsersByRole(1));

         return "property/house_form";
     }

     // 2. 修改：跳转编辑页面
     @GetMapping("/houses/edit/{id}")
     public String showEditHouseForm(@PathVariable("id") Long id, Model model) {
         House house = houseService.findById(id);
         model.addAttribute("house", house);

         // ✅ 新增：查出所有业主，传给前端
         model.addAttribute("owners", userService.findUsersByRole(1));

         return "property/house_form";
     }
    // 工单分配页面
    @GetMapping("/repair/orders")
    public String repairOrders(Model model) {
        List<RepairOrder> orders = repairOrderService.findUnassignedOrders();
        List<User> repairmen = userService.findUsersByRole(4); // 维修人员角色
        model.addAttribute("orders", orders);
        model.addAttribute("repairmen", repairmen);
        return "property/repair_orders";
    }

    // 分配工单
    @PostMapping("/repair/assign/{id}")
    public String assignOrder(@PathVariable Long id,
                              @RequestParam("repairmanId") Long repairmanId) {
        repairOrderService.assignOrder(id, repairmanId);
        return "redirect:/property/repair/orders";
    }

     // --- 公告管理 ---

     @GetMapping("/announcements")
     public String announcements(Model model) {
         model.addAttribute("announcements", announcementMapper.findAll());
         return "property/announcements";
     }

     // 跳转添加
     @GetMapping("/announcements/add")
     public String addAnnouncementPage(Model model) {
         // ⬇️ 必须传一个空对象过去，否则前端 th:object="${announcement}" 找不到东西会报错
         model.addAttribute("announcement", new Announcement());
         return "property/announcement_form";
     }

     // ✅ 新增：跳转编辑
     @GetMapping("/announcements/edit/{id}")
     public String editAnnouncementPage(@PathVariable("id") Long id, Model model) {
         // 查出来，放进model，表单会自动回显
         Announcement announcement = announcementMapper.findById(id);
         model.addAttribute("announcement", announcement);
         return "property/announcement_form"; // 复用同一个表单页面
     }

     // ✅ 修改：保存逻辑 (区分新增和更新)
     @PostMapping("/announcements/save")
     public String saveAnnouncement(Announcement announcement) {
         if (announcement.getId() == null) {
             // 没有ID，说明是新增
             announcement.setCreateTime(new java.util.Date());
             announcementMapper.insert(announcement);
         } else {
             // 有ID，说明是编辑
             announcementMapper.update(announcement);
         }
         return "redirect:/property/announcements";
     }

     // ✅ 新增：删除逻辑
     @GetMapping("/announcements/delete/{id}")
     public String deleteAnnouncement(@PathVariable("id") Long id) {
         announcementMapper.delete(id);
         return "redirect:/property/announcements";
     }



    @GetMapping("/permissions")
    public String permissions(Model model) {
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        return "property/permissions";
    }

    @PostMapping("/permissions/update/{id}")
    public String updatePermission(@PathVariable Long id,
                                   @RequestParam("role") int role) {
        userService.updateUserRole(id, role);
        return "redirect:/property/permissions";
    }

    // 1. 保存房产的方法
    @PostMapping("/houses/save")
    public String saveHouse(House house) {
        if (house.getId() == null) {
            // 设置创建时间等默认值（如果 XML 没处理的话）
            house.setCreateTime(new java.util.Date());
            houseService.save(house); // 需要在 Service 实现 insert
        } else {
            houseService.update(house); // 需要在 Service 实现 update
        }
        return "redirect:/property/houses";
    }

    // 处理删除请求
    @GetMapping("/houses/delete/{id}")
    public String deleteHouse(@PathVariable("id") Long id) {
        // 之前这里可能会报错，现在 HouseService 里有 delete 方法了，就不报错了
        houseService.delete(id);
        return "redirect:/property/houses";
    }






     @Autowired
     private AnnouncementMapper announcementMapper;

     // 记得导入 ParkingSpace 和 ParkingSpaceMapper
     @Autowired
     private com.property.management.mapper.ParkingSpaceMapper parkingSpaceMapper;

     // --- 停车位管理 ---

     // 1. 列表页
     @GetMapping("/parking")
     public String parkingList(Model model) {
         model.addAttribute("parkings", parkingSpaceMapper.findAll());
         return "property/parking"; // 指向列表页
     }

     // 2. 跳转新增页面 (你的报错就是缺这个！)
     @GetMapping("/parking/add")
     public String addParkingPage(Model model) {
         model.addAttribute("parking", new com.property.management.entity.ParkingSpace());
         return "property/parking_form"; // 指向表单页
     }

     // 3. 跳转编辑页面
     @GetMapping("/parking/edit/{id}")
     public String editParkingPage(@PathVariable("id") Long id, Model model) {
         model.addAttribute("parking", parkingSpaceMapper.findById(id));
         return "property/parking_form";
     }

     // 4. 保存 (新增或修改)
     @PostMapping("/parking/save")
     public String saveParking(com.property.management.entity.ParkingSpace parking) {
         if (parking.getId() == null) {
             parkingSpaceMapper.insert(parking);
         } else {
             parkingSpaceMapper.update(parking);
         }
         return "redirect:/property/parking";
     }

     // 5. 删除
     @GetMapping("/parking/delete/{id}")
     public String deleteParking(@PathVariable("id") Long id) {
         parkingSpaceMapper.delete(id);
         return "redirect:/property/parking";
     }

     // --- 用户管理 (新增) ---

     // 1. 跳转到“添加用户”页面
     @GetMapping("/users/add")
     public String addUserPage(Model model) {
         model.addAttribute("user", new User());
         return "property/user_form"; // 指向新页面
     }

     // 2. 保存用户 (含角色分配)
     @PostMapping("/users/save")
     public String saveUser(User user) {
         // 设置默认值
         if (user.getId() == null) {
             user.setCreateTime(new java.util.Date());
             user.setStatus(1); // 默认启用
             userService.save(user);
         } else {
             userService.update(user);
         }
         return "redirect:/property/users";
     }

     // 3. (可选) 删除用户
     @GetMapping("/users/delete/{id}")
     public String deleteUser(@PathVariable("id") Integer id) {
         userService.delete(id);
         return "redirect:/property/users";
     }
 }
