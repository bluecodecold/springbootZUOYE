package com.property.management.service.impl;

import com.property.management.entity.Bill;
import com.property.management.mapper.BillMapper;
import com.property.management.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillServiceImpl implements BillService {

    @Autowired
    private BillMapper billMapper;

    @Override
    public List<Bill> findAll() {
        return billMapper.findAll();
    }

    @Override
    public Bill findById(Long id) {
        return billMapper.findById(id);
    }

    @Override
    public void save(Bill bill) {
        billMapper.insert(bill);
    }

    @Override
    public void update(Bill bill) {
        billMapper.update(bill);
    }

    @Override
    public void delete(Long id) {
        billMapper.delete(id);
    }

    @Override
    public List<Bill> findArrearsBills() {
        return billMapper.findArrearsBills();
    }

    // ✅ 实现
    @Override
    public List<Bill> findBills(String keyword, String billType, Integer status) {
        return billMapper.findBills(keyword, billType, status);
    }

}
