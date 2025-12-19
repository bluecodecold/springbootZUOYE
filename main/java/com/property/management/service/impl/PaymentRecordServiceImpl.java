package com.property.management.service.impl;

import com.property.management.entity.PaymentRecord;
import com.property.management.mapper.PaymentRecordMapper;
import com.property.management.service.PaymentRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentRecordServiceImpl implements PaymentRecordService {
    @Autowired
    private PaymentRecordMapper paymentRecordMapper;

    // ✅ 确保这里实现了带参数的方法
    @Override
    public List<PaymentRecord> findAll(String keyword, String billType) {
        return paymentRecordMapper.findAll(keyword, billType);
    }
    @Override
    public PaymentRecord findById(Long id) {
        return paymentRecordMapper.findById(Math.toIntExact(id));
    }

    @Override
    public void save(PaymentRecord paymentRecord) {
        paymentRecordMapper.insert(paymentRecord);
    }

    @Override
    public void update(PaymentRecord paymentRecord) {
        paymentRecordMapper.update(paymentRecord);
    }

    @Override
    public void delete(Long id) {
        paymentRecordMapper.delete(Math.toIntExact(id));
    }
}