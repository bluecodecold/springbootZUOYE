package com.property.management.service.impl;

import com.property.management.entity.RepairOrder;
import com.property.management.mapper.RepairOrderMapper;
import com.property.management.service.RepairOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepairOrderServiceImpl implements RepairOrderService {

    @Autowired
    private RepairOrderMapper repairOrderMapper;

    /**
     * 根据状态和维修人员统计工单数量
     * @param status 工单状态
     * @param assignTo 维修人员ID
     * @return 数量
     */
    @Override
    public int countByStatusAndAssignee(Integer status, Long assignTo) {
        return repairOrderMapper.countByStatusAndAssignee(status, assignTo);
    }

    /**
     * 根据维修人员获取工单列表
     * @param assignTo 维修人员ID
     * @return 工单列表
     */
    @Override
    public List<RepairOrder> findByAssignee(Long assignTo) {
        return repairOrderMapper.findByAssignee(assignTo);
    }

    /**
     * 根据状态和维修人员获取工单列表
     * @param status 工单状态
     * @param assignTo 维修人员ID
     * @return 工单列表
     */
    @Override
    public List<RepairOrder> findByStatusAndAssignee(Integer status, Long assignTo) {
        return repairOrderMapper.findByStatusAndAssignee(status, assignTo);
    }

    /**
     * 根据工单ID查询工单
     * @param id 工单ID
     * @return 工单
     */
    @Override
    public RepairOrder findById(Long id) {
        return repairOrderMapper.findById(id);
    }

    /**
     * 更新工单
     * @param order 工单对象
     */
    @Override
    public void update(RepairOrder order) {
        repairOrderMapper.update(order);
    }

    /**
     * 查询未分配工单
     * @return 工单列表
     */
    @Override
    public List<RepairOrder> findUnassignedOrders() {
        return repairOrderMapper.findUnassignedOrders();
    }

    /**
     * 分配工单给维修人员
     * @param id 工单ID
     * @param assignTo 维修人员ID
     */
    @Override
    public void assignOrder(Long id, Long assignTo) {
        repairOrderMapper.assignOrder(id, assignTo);
    }

    /**
     * 根据业主ID查询工单
     * @param ownerId 业主ID
     * @return 工单列表
     */
    @Override
    public List<RepairOrder> findByOwnerId(Long ownerId) {
        return repairOrderMapper.findByOwnerId(ownerId);
    }

    /**
     * 插入新工单
     * @param repairOrder 工单对象
     */
    @Override
    public void insert(RepairOrder repairOrder) {
        repairOrderMapper.insert(repairOrder);
    }
}
