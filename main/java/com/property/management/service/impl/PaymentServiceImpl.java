package com.property.management.service.impl;

import com.property.management.entity.Payment;
import com.property.management.service.PaymentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public Payment createPayment(Long billId, Long userId, String paymentMethod, BigDecimal amount) {
        Payment payment = new Payment();
        payment.setBillId(billId);
        payment.setUserId(userId);
        payment.setPaymentMethod(paymentMethod);
        payment.setAmount(amount);
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setStatus("SUCCESS");
        payment.setPaymentDate(new java.util.Date());
        // 这里应该保存到数据库，暂时返回模拟数据
        return payment;
    }

    @Override
    public Payment verifyPayment(String transactionId) {
        Payment payment = new Payment();
        payment.setTransactionId(transactionId);
        payment.setStatus("VERIFIED");
        // 这里应该从数据库查询，暂时返回模拟数据
        return payment;
    }

    @Override
    public List<Payment> getUserPayments(Long userId) {
        // 这里应该从数据库查询，暂时返回空列表
        return new ArrayList<>();
    }

    @Override
    public List<Payment> getBillPayments(Long billId) {
        // 这里应该从数据库查询，暂时返回空列表
        return new ArrayList<>();
    }
}
