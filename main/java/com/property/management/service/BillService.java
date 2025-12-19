package com.property.management.service;

import com.property.management.entity.Bill;
import java.util.List;

public interface BillService {
    List<Bill> findAll();
    Bill findById(Long id);
    void save(Bill bill);
    void update(Bill bill);
    void delete(Long id);
    List<Bill> findArrearsBills();

    // ✅ 新增
    List<Bill> findBills(String keyword, String billType, Integer status);
}