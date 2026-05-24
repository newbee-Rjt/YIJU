package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.LeaseTerm;
import com.project.lease.web.common.mapper.LeaseTermMapper;
import com.project.lease.web.common.service.LeaseTermService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
@Service
public class LeaseTermServiceImpl extends ServiceImpl<LeaseTermMapper, LeaseTerm> implements LeaseTermService {
    @Autowired
    private LeaseTermMapper leaseTermMapper;
    @Override
    public List<LeaseTerm> listByRoomId(Long id) {
        return leaseTermMapper.selectRoomLeaseTermByRoomId(id);
    }
}
