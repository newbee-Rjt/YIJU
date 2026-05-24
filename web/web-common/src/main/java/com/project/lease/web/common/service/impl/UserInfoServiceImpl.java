package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.UserInfo;
import com.project.lease.web.common.service.UserInfoService;
import com.project.lease.web.common.mapper.UserInfoMapper;
import org.springframework.stereotype.Service;

/**
* @author HI
* @description 针对表【user_info(用户信息表)】的数据库操作Service实现
* @createDate 2025-07-29 15:48:00
*/
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo>
    implements UserInfoService {

}




