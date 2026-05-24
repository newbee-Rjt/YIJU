package com.project.lease.web.app.controller;

import com.project.lease.common.login.LoginUserHolder;
import com.project.lease.common.result.Result;
import com.project.lease.model.entity.ViewAppointment;
import com.project.lease.model.vo.app.AppAppointmentDetailVo;
import com.project.lease.model.vo.app.AppAppointmentItemVo;
import com.project.lease.web.common.service.ViewAppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@Tag(name = "看房预约信息")
@RestController
@RequestMapping("/app/appointment")
public class ViewAppointmentController {

    @Autowired
    private ViewAppointmentService service;
    @Operation(summary = "保存或更新看房预约")
    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(@RequestBody ViewAppointment viewAppointment) {

        viewAppointment.setUserId(LoginUserHolder.getLoginUser().getUserId());
        service.saveOrUpdate(viewAppointment);
        return Result.ok();
    }

    @Operation(summary = "查询个人预约看房列表")
    @GetMapping("listItem")
    public Result listItem() {
        List<AppAppointmentItemVo> list = service.listItemByUserId(LoginUserHolder.getLoginUser().getUserId());
        return Result.ok(list);
    }

    @GetMapping("getDetailById")
    @Operation(summary = "根据ID查询预约详情信息")
    public Result<AppAppointmentDetailVo> getDetailById(Long id) {
        AppAppointmentDetailVo appointmentDetailVo = service.getDetailById(id);
        return Result.ok(appointmentDetailVo);
    }
}