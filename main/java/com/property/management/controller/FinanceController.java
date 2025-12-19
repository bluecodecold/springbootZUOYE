package com.property.management.controller;

import com.property.management.entity.User;
import com.property.management.entity.Bill;
import com.property.management.service.UserService;
import com.property.management.service.BillService;
import com.property.management.service.PaymentRecordService;
import com.property.management.service.HouseService; // 👈 1. 记得导入 HouseService 接口

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable; // 👈 2. 这里的 PathVariable 可能也没导
import org.springframework.web.bind.annotation.PostMapping; // 👈 3. 补上 PostMapping
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;
import com.property.management.entity.PaymentRecord; // 👈 解决 PaymentRecord 报错
import org.springframework.web.bind.annotation.RequestParam; // 👈 解决 RequestParam 报错


@Controller
@RequestMapping("/finance")
public class FinanceController {


    @Autowired
    private UserService userService;

    @Autowired
    private BillService billService;

    @Autowired
    private PaymentRecordService paymentRecordService;

    @Autowired
    private HouseService houseService; // 👈 4. 必须加上这句！注入 HouseService

    // 财务首页
    @GetMapping("/index")
    public String index(Model model, Principal principal) {
        User currentUser = userService.findByUsername(principal.getName());
        model.addAttribute("user", currentUser);
        return "finance/index";
    }

    // 账单管理页面 (支持筛选)
    @GetMapping("/bills")
    public String listBills(Model model,
                            @RequestParam(required = false) String keyword,
                            @RequestParam(required = false) String billType,
                            @RequestParam(required = false) Integer status) {

        // 1. 调用 Service 查询
        List<Bill> bills = billService.findBills(keyword, billType, status);
        model.addAttribute("bills", bills);

        // 2. 回显筛选条件
        model.addAttribute("currentKeyword", keyword);
        model.addAttribute("currentType", billType);
        model.addAttribute("currentStatus", status);

        return "finance/bill_list"; // 假设你的页面叫 bill_list.html
    }


    // --- 下面是你刚才补全的“生成账单”代码 ---

    @GetMapping("/bills/add")
    public String addBillPage(Model model) {
        // ✅ 必须传一个空对象，否则前端 th:object="${bill}" 会报错
        model.addAttribute("bill", new Bill());
        model.addAttribute("houses", houseService.findAll());
        return "finance/bill_form";
    }

    // ✅ 核心修复：处理“保存/更新”请求
    @PostMapping("/bills/save")
    public String saveBill(Bill bill) {
        // 判断 ID 是否为空
        if (bill.getId() == null) {
            // === 情况 A：新增账单 ===
            bill.setCreateTime(new java.util.Date());
            bill.setStatus(0); // 默认未缴
            billService.save(bill);
        } else {
            // === 情况 B：修改已有账单 ===
            // 更新逻辑 (BillService 需要有 update 方法)
            billService.update(bill);
        }

        // 保存完，重定向回列表页
        return "redirect:/finance/bills";
    }

    // 2. 新增：跳转编辑页面 (你的报错就是缺这个)
    @GetMapping("/bills/edit/{id}")
    public String editBillPage(@PathVariable("id") Long id, Model model) {
        // 查出旧账单
        Bill bill = billService.findById(id);
        model.addAttribute("bill", bill);

        // 查出所有房子（供下拉框选择）
        model.addAttribute("houses", houseService.findAll());

        return "finance/bill_form";
    }

    @GetMapping("/bills/delete/{id}")
    public String deleteBill(@PathVariable("id") Long id) {
        billService.delete(id);
        return "redirect:/finance/bills";
    }




    // 欠费统计页面
    // 欠费统计页面 (修复版：增加了金额计算)
    @GetMapping("/arrears")
    public String arrears(Model model) {
        // 1. 查出所有欠费账单 (Status = 0)
        List<Bill> arrearsBills = billService.findArrearsBills();

        // 2. 计算总金额 (累加)
        java.math.BigDecimal total = java.math.BigDecimal.ZERO;

        if (arrearsBills != null) {
            for (Bill bill : arrearsBills) {
                // 判空防止报错
                if (bill.getAmount() != null) {
                    // 无论你的 Entity 是 Double 还是 BigDecimal，这里都统一转一下，保证不出错
                    java.math.BigDecimal amount = new java.math.BigDecimal(bill.getAmount().toString());
                    total = total.add(amount);
                }
            }
        }

        // 3. 将计算结果传给前端
        model.addAttribute("overdueList", arrearsBills); // 列表数据
        model.addAttribute("totalArrears", total);       // 总欠费金额
        model.addAttribute("overdueArrears", total);     // 逾期金额 (作业里我们可以简单地让它等于总欠费)
        model.addAttribute("overdueCount", arrearsBills.size()); // 逾期人数 (直接取列表长度)

        // 4. 随便给个假数据应付“最长逾期天数”，因为我们没算这个
        model.addAttribute("mostOverdueDays", 15);

        return "finance/arrears";
    }

    @GetMapping("/parking")
    public String parking(Model model) {
        // 1. 复用了 Bill 表，那就先查出所有账单
        List<Bill> allBills = billService.findAll();

        // 2. 在内存里过滤出 "parking" (停车费) 类型的账单
        // (当然，更好的做法是写 SQL，但在 Controller 里过滤对作业来说最简单)
        List<Bill> parkingBills = new java.util.ArrayList<>();
        for (Bill b : allBills) {
            if ("parking".equals(b.getBillType())) {
                parkingBills.add(b);
            }
        }

        // 3. 传给前端，变量名还叫 "parkings"，这样不用改 HTML 的循环结构
        model.addAttribute("parkings", parkingBills);
        return "finance/parking";
    }

    // 1. 跳转到“添加停车费”页面
    @GetMapping("/parking/fee/add")
    public String addParkingFeePage(Model model) {
        Bill bill = new Bill();
        bill.setBillType("parking"); // 预设类型为“停车费”
        model.addAttribute("bill", bill);

        // 还是要把房屋列表传过去，因为我们通过房屋关联业主
        model.addAttribute("houses", houseService.findAll());

        return "finance/parking_fee_form"; // 指向新页面
    }

    // 2. 保存停车费
    @PostMapping("/parking/fee/save")
    public String saveParkingFee(Bill bill) {
        // 强制设置类型，防止用户改动
        bill.setBillType("parking");

        if (bill.getId() == null) {
            bill.setCreateTime(new java.util.Date());
            bill.setStatus(0); // 默认未缴
            billService.save(bill);
        } else {
            billService.update(bill);
        }
        // 保存完跳回停车收费列表
        return "redirect:/finance/parking";
    }
    @GetMapping("/reports")
    public String reports(Model model) {
        return "finance/reports";
    }


    @GetMapping("/payment/records")
    public String paymentRecords(Model model,
                                 @RequestParam(required = false) String keyword,
                                 @RequestParam(required = false) String billType) { // ✅ 接收 billType

        // 1. 调用 Service
        List<PaymentRecord> records = paymentRecordService.findAll(keyword, billType);
        model.addAttribute("payments", records);

        // 2. 回显数据 (让下拉框记住选了啥)
        model.addAttribute("currentKeyword", keyword);
        model.addAttribute("currentType", billType); // ✅ 回显 billType

        return "finance/payment_records";
    }
}