package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.AttrKey;
import com.project.lease.model.vo.attr.AttrKeyVo;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
public interface AttrKeyMapper extends BaseMapper<AttrKey> {
    List<AttrKeyVo> listAttrInfo();
}
