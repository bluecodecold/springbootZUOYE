package com.property.management.service;

import com.property.management.entity.House;
import java.util.List;

public interface HouseService {
    List<House> findAll();
    House findById(Long id);
    List<House> findByOwnerId(Long ownerId);

    // ✅ 新增下面这三个方法
    void save(House house);
    void update(House house);
    void delete(Long id);
}