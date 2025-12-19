package com.property.management.service;

import com.property.management.entity.PaymentRecord;
import java.util.List;

public interface PaymentRecordService {
    // ✅ 这才是我们要改的地方
    List<PaymentRecord> findAll(String keyword, String billType);

    PaymentRecord findById(Long id);
    void save(PaymentRecord paymentRecord);
    void update(PaymentRecord paymentRecord);
    void delete(Long id);
}