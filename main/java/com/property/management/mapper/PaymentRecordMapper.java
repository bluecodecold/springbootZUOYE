package com.property.management.mapper;

import com.property.management.entity.PaymentRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PaymentRecordMapper {
    // ✅ 修改：只保留 keyword 和 billType
    List<PaymentRecord> findAll(@Param("keyword") String keyword,
                                @Param("billType") String billType);
    PaymentRecord findById(@Param("id") Integer id);
    int insert(PaymentRecord paymentRecord);
    int update(PaymentRecord paymentRecord);
    int delete(@Param("id") Integer id);
}