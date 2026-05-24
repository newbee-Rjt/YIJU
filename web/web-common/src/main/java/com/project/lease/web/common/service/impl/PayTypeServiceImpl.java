package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.PaymentType;
import com.project.lease.web.common.mapper.PayTypeMapper;
import com.project.lease.web.common.service.PayTypeService;
import org.springframework.stereotype.Service;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
@Service
public class PayTypeServiceImpl extends ServiceImpl<PayTypeMapper, PaymentType> implements PayTypeService {
}
