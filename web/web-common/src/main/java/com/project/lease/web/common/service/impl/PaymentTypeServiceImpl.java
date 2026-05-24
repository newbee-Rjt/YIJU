package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.PaymentType;
import com.project.lease.web.common.mapper.PaymentTypeMapper;
import com.project.lease.web.common.service.PaymentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author HI
* @description 针对表【payment_type(支付方式表)】的数据库操作Service实现
* @createDate 2025-07-29 15:48:00
*/
@Service
public class PaymentTypeServiceImpl extends ServiceImpl<PaymentTypeMapper, PaymentType> implements PaymentTypeService {

    @Autowired
    private PaymentTypeMapper paymentTypeMapper;
    @Override
    public List<PaymentType> listByRoomId(Long id) {
        return paymentTypeMapper.selectRoomPaymentTypeByRoomId(id);
    }
}




