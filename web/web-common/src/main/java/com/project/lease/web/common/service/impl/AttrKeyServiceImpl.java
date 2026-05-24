package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.AttrKey;
import com.project.lease.model.vo.attr.AttrKeyVo;
import com.project.lease.web.common.mapper.AttrKeyMapper;
import com.project.lease.web.common.service.AttrKeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
@Service
public class AttrKeyServiceImpl extends ServiceImpl<AttrKeyMapper, AttrKey> implements AttrKeyService {

    @Autowired
    private AttrKeyMapper attrKeyMapper;
    @Override
    public List<AttrKeyVo> listAttrInfo() {

        return attrKeyMapper.listAttrInfo();
    }
}