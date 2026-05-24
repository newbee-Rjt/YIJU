package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.SystemPost;
import com.project.lease.web.common.mapper.SystemPostMapper;
import com.project.lease.web.common.service.SystemPostService;
import org.springframework.stereotype.Service;

/**
* @author HI
* @description 针对表【system_post(岗位信息表)】的数据库操作Service实现
* @createDate 2025-07-29 15:48:00
*/
@Service
public class SystemPostServiceImpl extends ServiceImpl<SystemPostMapper, SystemPost>
    implements SystemPostService {

}




