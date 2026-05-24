package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.FeeValue;
import com.project.lease.model.vo.fee.FeeValueVo;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
public interface FeeValueMapper extends BaseMapper<FeeValue> {
    List<FeeValueVo> selectListByApartmentId(Long id);
}
