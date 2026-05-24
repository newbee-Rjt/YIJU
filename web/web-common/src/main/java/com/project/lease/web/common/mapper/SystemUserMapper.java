package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.project.lease.model.entity.SystemUser;
import com.project.lease.model.vo.system.user.SystemUserItemVo;
import com.project.lease.model.vo.system.user.SystemUserQueryVo;
import org.apache.ibatis.annotations.Param;

/**
* @author HI
* @description 针对表【system_user(员工信息表)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.SystemUser
*/
public interface SystemUserMapper extends BaseMapper<SystemUser> {

    IPage<SystemUserItemVo> pageSystemUserByQuery(IPage<SystemUser> page,@Param("vo") SystemUserQueryVo queryVo);

    SystemUser getUserByUsername(String username);
}




