package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.FeeKey;
import com.project.lease.model.vo.fee.FeeKeyVo;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
public interface FeeKeyMapper extends BaseMapper<FeeKey> {
    List<FeeKeyVo> listFeeInfo();
}
