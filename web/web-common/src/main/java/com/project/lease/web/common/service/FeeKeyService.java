package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.FeeKey;
import com.project.lease.model.vo.fee.FeeKeyVo;

import java.util.List;

/**
* @author HI
* @description 针对表【fee_key(杂项费用名称表)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface FeeKeyService extends IService<FeeKey> {
    List<FeeKeyVo> listFeeInfo();
}
