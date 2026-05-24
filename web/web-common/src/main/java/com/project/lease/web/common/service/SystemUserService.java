package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.SystemUser;
import com.project.lease.model.vo.system.user.SystemUserItemVo;
import com.project.lease.model.vo.system.user.SystemUserQueryVo;

/**
* @author HI
* @description 针对表【system_user(员工信息表)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface SystemUserService extends IService<SystemUser> {

    IPage<SystemUserItemVo> pageSystemUserByQuery(IPage<SystemUser> page, SystemUserQueryVo queryVo);

    SystemUserItemVo getSystemUserById(Long id);
}
