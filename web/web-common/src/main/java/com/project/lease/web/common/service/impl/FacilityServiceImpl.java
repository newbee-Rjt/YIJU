package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.FacilityInfo;
import com.project.lease.web.common.mapper.FacilityMapper;
import com.project.lease.web.common.service.FacilityService;
import org.springframework.stereotype.Service;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
@Service
public class FacilityServiceImpl extends ServiceImpl<FacilityMapper, FacilityInfo> implements FacilityService {
}