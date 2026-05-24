package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.LabelInfo;

import java.util.List;


/**
 * @Author:HI
 * @createTime:2025-07-29
 */
public interface LabelInfoMapper extends BaseMapper<LabelInfo> {

    List<LabelInfo> selectListByApartmentId(Long id);

    List<LabelInfo> selectListByRoomId(Long roomId);
}
