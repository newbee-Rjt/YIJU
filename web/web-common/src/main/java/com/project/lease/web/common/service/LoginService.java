package com.project.lease.web.common.service;

import com.project.lease.model.vo.login.AppLoginVo;
import com.project.lease.model.vo.login.CaptchaVo;
import com.project.lease.model.vo.login.LoginVo;
import com.project.lease.model.vo.system.user.SystemUserInfoVo;
import com.project.lease.model.vo.user.UserInfoVo;

public interface LoginService {

    CaptchaVo getCaptcha();

    String login(LoginVo loginVo);

    SystemUserInfoVo getUserInfoById(Long userId);

    CaptchaVo getSMSCode(String phone);

    String appLogin(AppLoginVo loginVo);

    UserInfoVo getAppLoginUserInfoById(Long userId);
}

