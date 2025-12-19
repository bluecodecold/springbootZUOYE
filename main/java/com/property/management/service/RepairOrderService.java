package com.property.management.service;

import com.property.management.entity.RepairOrder;
import java.util.List;

public interface RepairOrderService {

    /**
     * 根据状态和维修人员统计工单数量
     * @param status 工单状态
     * @param assignTo 维修人员ID
     * @return 数量
     */
    int countByStatusAndAssignee(Integer status, Long assignTo);

    /**
     * 根据维修人员获取工单列表
     * @param assignTo 维修人员ID
     * @return 工单列表
     */
    List<RepairOrder> findByAssignee(Long assignTo);

    /**
     * 根据状态和维修人员获取工单列表
     * @param status 工单状态
     * @param assignTo 维修人员ID
     * @return 工单列表
     */
    List<RepairOrder> findByStatusAndAssignee(Integer status, Long assignTo);

    /**
     * 根据工单ID查询工单
     * @param id 工单ID
     * @return 工单
     */
    RepairOrder findById(Long id);

    /**
     * 更新工单
     * @param order 工单对象
     */
    void update(RepairOrder order);

    /**
     * 查询未分配工单
     * @return 工单列表
     */
    List<RepairOrder> findUnassignedOrders();

    /**
     * 分配工单给维修人员
     * @param id 工单ID
     * @param assignTo 维修人员ID
     */
    void assignOrder(Long id, Long assignTo);

    /**
     * 根据业主ID查询工单
     * @param ownerId 业主ID
     * @return 工单列表
     */
    List<RepairOrder> findByOwnerId(Long ownerId);

    /**
     * 插入新工单
     * @param repairOrder 工单对象
     */
    void insert(RepairOrder repairOrder);
}
