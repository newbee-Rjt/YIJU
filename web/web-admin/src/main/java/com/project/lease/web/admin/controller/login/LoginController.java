package com.project.lease.web.admin.controller.login;


import com.project.lease.common.login.LoginUserHolder;
import com.project.lease.common.result.Result;
import com.project.lease.model.vo.login.CaptchaVo;
import com.project.lease.model.vo.login.LoginVo;
import com.project.lease.model.vo.system.user.SystemUserInfoVo;
import com.project.lease.web.common.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台管理系统登录管理")
@RestController
@RequestMapping("/admin")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @Operation(summary = "获取图形验证码")
    @GetMapping("login/captcha")
    public Result<CaptchaVo> getCaptcha() {
        CaptchaVo captcha = loginService.getCaptcha();
        return Result.ok(captcha);
    }

    @Operation(summary = "登录")
    @PostMapping("login")
    public Result<String> login(@RequestBody LoginVo loginVo) {
        String token = loginService.login(loginVo);
        return Result.ok(token);
    }

//    @Operation(summary = "获取登陆用户个人信息")
//    @GetMapping("info")
//    public Result<SystemUserInfoVo> info(@RequestHeader("leaseToken") String token) {
//        Claims claims = JwtUtil.parseToken(token);
//        Long userId = claims.get("userId", Long.class);
//        SystemUserInfoVo userInfoVo = loginService.getUserInfoById(userId);
//        return Result.ok(userInfoVo);
//    }
    @Operation(summary = "获取登陆用户个人信息")
    @GetMapping("info")
    public Result<SystemUserInfoVo> info() {
        SystemUserInfoVo userInfo = loginService.getUserInfoById(LoginUserHolder.getLoginUser().getUserId());
        return Result.ok(userInfo);
    }
}