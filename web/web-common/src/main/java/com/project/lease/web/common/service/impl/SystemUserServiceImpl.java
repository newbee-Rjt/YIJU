package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.SystemPost;
import com.project.lease.model.entity.SystemUser;
import com.project.lease.model.vo.system.user.SystemUserItemVo;
import com.project.lease.model.vo.system.user.SystemUserQueryVo;
import com.project.lease.web.common.mapper.SystemPostMapper;
import com.project.lease.web.common.mapper.SystemUserMapper;
import com.project.lease.web.common.service.SystemUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author HI
 * @description 针对表【system_user(员工信息表)】的数据库操作Service实现
 * @createDate 2025-07-29 15:48:00
 */
@Service
public class SystemUserServiceImpl extends ServiceImpl<SystemUserMapper, SystemUser> implements SystemUserService {

    @Autowired
    private SystemUserMapper systemUserMapper;
    @Autowired
    private SystemPostMapper systemPostMapper;
    @Override
    public IPage<SystemUserItemVo> pageSystemUserByQuery(IPage<SystemUser> page, SystemUserQueryVo queryVo) {
        return systemUserMapper.pageSystemUserByQuery(page,queryVo);
    }

    @Override
    public SystemUserItemVo getSystemUserById(Long id) {
        // 得到用户
        SystemUser systemUser = systemUserMapper.selectById(id);
        // 得到岗位信息
        SystemPost systemPost = systemPostMapper.selectById(systemUser.getPostId());

        SystemUserItemVo systemUserItemVo = new SystemUserItemVo();
        BeanUtils.copyProperties(systemUser,systemUserItemVo);
        systemUserItemVo.setPostName(systemPost.getName());
        return systemUserItemVo;
    }
}




