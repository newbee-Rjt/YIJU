package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.lease.model.entity.RoomInfo;
import com.project.lease.model.vo.app.AppRoomItemVo;
import com.project.lease.model.vo.app.AppRoomQueryVo;
import com.project.lease.model.vo.room.RoomItemVo;
import com.project.lease.model.vo.room.RoomQueryVo;
import org.apache.ibatis.annotations.Param;

/**
* @author HI
* @description 针对表【room_info(房间信息表)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.RoomInfo
*/
public interface RoomInfoMapper extends BaseMapper<RoomInfo> {

    IPage<RoomItemVo> selectRoomInfoByPage(IPage<RoomItemVo> page, @Param("vo") RoomQueryVo queryVo);

    IPage<AppRoomItemVo> pageRoomItemByQuery(Page<AppRoomItemVo> page, @Param("vo") AppRoomQueryVo queryVo);

    IPage<AppRoomItemVo> pageItemByApartmentId(IPage<AppRoomItemVo> page, Long id);
}




