package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.LabelInfo;
import com.project.lease.web.common.service.LabelInfoService;
import com.project.lease.web.common.mapper.LabelInfoMapper;
import org.springframework.stereotype.Service;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
@Service
public class LabelInfoServiceImpl extends ServiceImpl<LabelInfoMapper, LabelInfo> implements LabelInfoService {
}