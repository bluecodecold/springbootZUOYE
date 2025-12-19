package com.property.management.service;

import com.property.management.entity.Payment;
import java.math.BigDecimal;
import java.util.List;

public interface PaymentService {
    Payment createPayment(Long billId, Long userId, String paymentMethod, BigDecimal amount);
    Payment verifyPayment(String transactionId);
    List<Payment> getUserPayments(Long userId);
    List<Payment> getBillPayments(Long billId);

}