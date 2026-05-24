package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.RoomPaymentType;
import com.project.lease.web.common.service.RoomPaymentTypeService;
import com.project.lease.web.common.mapper.RoomPaymentTypeMapper;
import org.springframework.stereotype.Service;

/**
* @author HI
* @description 针对表【room_payment_type(房间&支付方式关联表)】的数据库操作Service实现
* @createDate 2025-07-29 15:48:00
*/
@Service
public class RoomPaymentTypeServiceImpl extends ServiceImpl<RoomPaymentTypeMapper, RoomPaymentType>
    implements RoomPaymentTypeService {

}




