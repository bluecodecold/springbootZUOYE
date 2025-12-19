package com.property.management.mapper;
import com.property.management.entity.ParkingSpace;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ParkingSpaceMapper {
    List<ParkingSpace> findAll();
    ParkingSpace findById(@Param("id") Long id);
    int insert(ParkingSpace parkingSpace);
    int update(ParkingSpace parkingSpace);
    int delete(@Param("id") Long id);
}