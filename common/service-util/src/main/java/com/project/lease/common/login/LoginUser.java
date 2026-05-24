package com.project.lease.common.login;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @Author:HI
 * @createTime:2025-07-31
 */
@Data
@AllArgsConstructor
public class LoginUser {

    private Long userId;
    private String username;
}
