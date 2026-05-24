package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.PaymentType;

import java.util.List;

/**
* @author HI
* @description 针对表【payment_type(支付方式表)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface PaymentTypeService extends IService<PaymentType> {

    List<PaymentType> listByRoomId(Long id);
}
