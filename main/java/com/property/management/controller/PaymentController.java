package com.property.management.controller;

import com.property.management.entity.Bill;
import com.property.management.service.BillService;
import com.property.management.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private com.property.management.service.PaymentRecordService paymentRecordService;
    @Autowired
    private PaymentService paymentService;

    // 🔴 必须注入 BillService，用来修改账单状态
    @Autowired
    private BillService billService;

    // ✅ 新增的“一键缴费”方法
    @GetMapping("/quickPay/{billId}")
    public String quickPay(@PathVariable("billId") Long billId) {
        processPayment(billId); // 抽离成通用方法
        return "redirect:/owner/bills";
    }

    // --- 2. 财务的一键收费 ---
    @GetMapping("/quickPayParking/{billId}")
    public String quickPayParking(@PathVariable("billId") Long billId) {
        processPayment(billId); // 复用逻辑
        return "redirect:/finance/parking";
    }

    // --- ✅ 通用缴费逻辑 (改状态 + 记流水) ---
    // --- ✅ 通用缴费逻辑 (修复版) ---
    private void processPayment(Long billId) {
        // 1. 查账单
        Bill bill = billService.findById(billId);

        if (bill != null && bill.getStatus() == 0) { // 只有未缴费的才处理
            // A. 改账单状态
            bill.setStatus(1);
            billService.update(bill);

            // B. 插入一条收费记录
            com.property.management.entity.PaymentRecord record = new com.property.management.entity.PaymentRecord();


            record.setBillId(Long.valueOf(bill.getId()));

            record.setAmount(bill.getAmount());
            record.setPaymentTime(new java.util.Date());
            record.setPaymentMethod("在线支付");
            record.setRemark("一键缴费成功");

            // 处理 User ID (同样需要转 Long)
            if (bill.getHouse() != null && bill.getHouse().getUser() != null) {
                record.setUserId(Long.valueOf(bill.getHouse().getUser().getId()));
            } else {
                record.setUserId(1L); // 默认 ID 也必须是 Long
            }

            paymentRecordService.save(record);
        }
    }


}