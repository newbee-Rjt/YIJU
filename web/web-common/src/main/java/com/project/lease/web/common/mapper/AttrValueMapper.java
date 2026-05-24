package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.AttrValue;
import com.project.lease.model.vo.attr.AttrValueVo;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */
public interface AttrValueMapper extends BaseMapper<AttrValue> {
    List<AttrValueVo> selectListByRoomId(Long roomId);
}
