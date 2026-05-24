package com.project.lease.model.vo.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@Data
@Schema(description = "APP端登录实体")
public class AppLoginVo {

    @Schema(description = "手机号码")
    private String phone;

    @Schema(description = "短信验证码")
    private String code;
}