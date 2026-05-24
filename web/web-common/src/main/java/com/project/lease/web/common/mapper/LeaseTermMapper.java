package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.LeaseTerm;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
public interface LeaseTermMapper extends BaseMapper<LeaseTerm> {
    List<LeaseTerm> selectRoomLeaseTermByRoomId(Long roomId);
}
