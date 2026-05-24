package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.RoomInfo;
import com.project.lease.model.vo.app.AppRoomDetailVo;
import com.project.lease.model.vo.app.AppRoomItemVo;
import com.project.lease.model.vo.app.AppRoomQueryVo;
import com.project.lease.model.vo.room.RoomDetailVo;
import com.project.lease.model.vo.room.RoomItemVo;
import com.project.lease.model.vo.room.RoomQueryVo;
import com.project.lease.model.vo.room.RoomSubmitVo;

/**
* @author HI
* @description 针对表【room_info(房间信息表)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface RoomInfoService extends IService<RoomInfo> {

    IPage<RoomItemVo> selectRoomInfoByPage(IPage<RoomItemVo> page, RoomQueryVo queryVo);

    RoomDetailVo getRoomDetailById(Long roomId);

    void saveOrUpdateRoomInfo(RoomSubmitVo roomSubmitVo);

    void removeRoomById(Long id);

    IPage<AppRoomItemVo> pageRoomItemByQuery(Page<AppRoomItemVo> page, AppRoomQueryVo queryVo);


    AppRoomDetailVo getAppRoomDetailById(Long id);

    IPage<AppRoomItemVo> pageItemByApartmentId(IPage<AppRoomItemVo> page, Long id);
}
