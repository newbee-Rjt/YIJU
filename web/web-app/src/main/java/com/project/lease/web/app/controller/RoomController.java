package com.project.lease.web.app.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.lease.common.result.Result;

import com.project.lease.model.vo.app.AppRoomDetailVo;
import com.project.lease.model.vo.app.AppRoomItemVo;
import com.project.lease.model.vo.app.AppRoomQueryVo;
import com.project.lease.model.vo.room.RoomDetailVo;
import com.project.lease.web.common.service.RoomInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@Tag(name = "房间信息")
@RestController
@RequestMapping("/app/room")
public class RoomController {

    @Autowired
    private RoomInfoService roomInfoService;

    @Operation(summary = "分页查询房间列表")
    @GetMapping("pageItem")
    public Result<IPage<AppRoomItemVo>> pageItem(@RequestParam long current, @RequestParam long size, AppRoomQueryVo queryVo) {
        Page<AppRoomItemVo> page = new Page<>(current, size);
        IPage<AppRoomItemVo> list = roomInfoService.pageRoomItemByQuery(page, queryVo);
        return Result.ok(list);
    }

    @Operation(summary = "根据id获取房间的详细信息")
    @GetMapping("getDetailById")
    public Result getDetailById(@RequestParam Long id) {
        AppRoomDetailVo roomInfo = roomInfoService.getAppRoomDetailById(id);
        return Result.ok(roomInfo);
    }

    @Operation(summary = "根据公寓id分页查询房间列表")
    @GetMapping("pageItemByApartmentId")
    public Result<IPage<AppRoomItemVo>> pageItemByApartmentId(@RequestParam long current, @RequestParam long size, @RequestParam Long id) {
        IPage<AppRoomItemVo> page = new Page<>(current, size);
        IPage<AppRoomItemVo> result = roomInfoService.pageItemByApartmentId(page, id);
        return Result.ok(result);
    }
}
