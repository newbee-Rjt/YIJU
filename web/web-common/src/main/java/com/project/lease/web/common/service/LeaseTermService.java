package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.LeaseTerm;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
public interface LeaseTermService extends IService<LeaseTerm> {
    List<LeaseTerm> listByRoomId(Long id);
}
