package com.property.management.mapper;

import com.property.management.entity.RepairOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper


public interface RepairOrderMapper {

    // 根据业主ID查询工单
    List<RepairOrder> findByOwnerId(@Param("ownerId") Long ownerId);
    // 插入新的报修


    void insert(RepairOrder repairOrder);


    // 根据工单ID查询工单详情
    RepairOrder findById(@Param("id") Long id);

    // 查询未分配工单
    List<RepairOrder> findUnassignedOrders();

    // 根据维修人员查询工单
    List<RepairOrder> findByAssignee(@Param("assignTo") Long assignTo);

    // 根据状态和维修人员查询工单
    List<RepairOrder> findByStatusAndAssignee(@Param("status") Integer status,
                                              @Param("assignTo") Long assignTo);

    // 根据状态和维修人员统计数量
    int countByStatusAndAssignee(@Param("status") Integer status,
                                 @Param("assignTo") Long assignTo);

    // 分配工单给维修人员
    void assignOrder(@Param("id") Long id, @Param("repairmanId") Long repairmanId);

    // 更新工单
    void update(RepairOrder repairOrder);
}
