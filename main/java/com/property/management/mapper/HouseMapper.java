package com.property.management.mapper;

import com.property.management.entity.House;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface HouseMapper {
    List<House> findByOwnerId(@Param("userId") Long userId);
    House findById(@Param("id") Long id);
    List<House> findAll();

    // ✅ 新增下面这三个
    int insert(House house);
    int update(House house);
    int delete(@Param("id") Long id);
}