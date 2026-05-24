package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.AttrKey;
import com.project.lease.model.vo.attr.AttrKeyVo;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-07-29
 */

public interface AttrKeyService extends IService<AttrKey> {
    List<AttrKeyVo> listAttrInfo();
}
