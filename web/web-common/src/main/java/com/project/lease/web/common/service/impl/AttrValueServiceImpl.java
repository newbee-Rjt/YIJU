package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.AttrValue;
import com.project.lease.web.common.service.AttrValueService;
import com.project.lease.web.common.mapper.AttrValueMapper;
import org.springframework.stereotype.Service;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
@Service
public class AttrValueServiceImpl extends ServiceImpl<AttrValueMapper, AttrValue> implements AttrValueService {
}