package com.property.management.mapper;

import com.property.management.entity.Bill;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface BillMapper {

    // 查询所有账单
    List<Bill> findAll();

    // 根据账单ID查询
    Bill findById(@Param("id") Long id);

    // 插入账单
    void insert(Bill bill);

    // 更新账单信息
    void update(Bill bill);

    // 删除账单
    void delete(@Param("id") Long id);

    // 查询所有欠费账单
    List<Bill> findArrearsBills();


    // ✅ 修改：增加 billId 参数 (现在有 4 个参数了)
    List<Bill> findByOwnerId(@Param("ownerId") Long ownerId,
                             @Param("status") Integer status,
                             @Param("billType") String billType,
                             @Param("billId") Long billId);

    // 根据房屋ID查询账单
    List<Bill> findByHouseId(@Param("houseId") Long houseId);

    // 更新账单状态
    void updateStatus(@Param("id") Long id, @Param("status") Integer status);

    // ✅ 新增：管理员多条件查询
    List<Bill> findBills(@Param("keyword") String keyword,
                         @Param("billType") String billType,
                         @Param("status") Integer status);
}
