package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.GraphInfo;
import com.project.lease.model.enums.ItemType;
import com.project.lease.model.vo.graph.GraphVo;

import java.util.List;

/**
* @author HI
* @description 针对表【graph_info(图片信息表)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.GraphInfo
*/
public interface GraphInfoMapper extends BaseMapper<GraphInfo> {

    List<GraphVo> selectListByItemTypeAndId(ItemType itemType, Long itemId);
}




