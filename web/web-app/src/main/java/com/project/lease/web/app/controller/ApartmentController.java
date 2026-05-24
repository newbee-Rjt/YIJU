package com.project.lease.web.app.controller;

import com.project.lease.common.result.Result;
import com.project.lease.model.vo.app.AppApartmentDetailVo;
import com.project.lease.web.common.service.ApartmentInfoService;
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
@RestController
@Tag(name = "公寓信息")
@RequestMapping("/app/apartment")
public class ApartmentController {
    @Autowired
    private ApartmentInfoService service;

    @Operation(summary = "根据id获取公寓信息")
    @GetMapping("getDetailById")
    public Result getDetailById(@RequestParam Long id) {
        AppApartmentDetailVo apartmentDetailVo = service.getAppApartmentDetailById(id);
        return Result.ok(apartmentDetailVo);
    }
}