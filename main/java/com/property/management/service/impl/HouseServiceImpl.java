package com.property.management.service.impl;

import com.property.management.entity.House;
import com.property.management.mapper.HouseMapper;
import com.property.management.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HouseServiceImpl implements HouseService {

    @Autowired
    private HouseMapper houseMapper;

    @Override
    public List<House> findAll() {
        return houseMapper.findAll();
    }

    @Override
    public House findById(Long id) {
        return houseMapper.findById(id);
    }

    @Override
    public List<House> findByOwnerId(Long ownerId) {
        return houseMapper.findByOwnerId(ownerId);
    }

    // ✅ 新增的实现代码
    @Override
    public void save(House house) {
        houseMapper.insert(house);
    }

    @Override
    public void update(House house) {
        houseMapper.update(house);
    }

    @Override
    public void delete(Long id) {
        houseMapper.delete(id);
    }
}