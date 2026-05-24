package com.project.lease.web.app.controller;

import com.project.lease.common.login.LoginUserHolder;
import com.project.lease.common.result.Result;
import com.project.lease.model.vo.login.AppLoginVo;
import com.project.lease.model.vo.login.CaptchaVo;
import com.project.lease.model.vo.login.LoginVo;
import com.project.lease.model.vo.user.UserInfoVo;
import com.project.lease.web.common.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@RestController
@Tag(name = "登录管理")
@RequestMapping("/app/")
public class LoginController {

    @Autowired
    private LoginService service;

    @GetMapping("login/getCode")
    @Operation(summary = "获取验证码")
    public Result getCode(@RequestParam String phone) {
        CaptchaVo captcha = service.getSMSCode(phone);
        return Result.ok(captcha);
    }

    @PostMapping("login")
    @Operation(summary = "登录")
    public Result login(@RequestBody AppLoginVo loginVo) {
        System.out.println("登录来了来了来了");
        System.out.println(loginVo);
        String token = service.appLogin(loginVo);
        return Result.ok(token);
    }

    @GetMapping("info")
    @Operation(summary = "获取登录用户信息")
    public Result<UserInfoVo> info() {
        UserInfoVo info = service.getAppLoginUserInfoById(LoginUserHolder.getLoginUser().getUserId());
        return Result.ok(info);
    }
}