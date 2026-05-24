package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.PaymentType;

import java.util.List;

/**
 * @author HI
 * @description 针对表【payment_type(支付方式表)】的数据库操作Mapper
 * @createDate 2025-07-29 15:48:00
 * @Entity com.project.lease.model.PaymentType
 */
public interface PaymentTypeMapper extends BaseMapper<PaymentType> {

    List<PaymentType> selectRoomPaymentTypeByRoomId(Long roomId);


}




