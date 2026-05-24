package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.FeeKey;
import com.project.lease.model.vo.fee.FeeKeyVo;
import com.project.lease.web.common.mapper.FeeKeyMapper;
import com.project.lease.web.common.service.FeeKeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author HI
* @description 针对表【fee_key(杂项费用名称表)】的数据库操作Service实现
* @createDate 2025-07-29 15:48:00
*/
@Service
public class FeeKeyServiceImpl extends ServiceImpl<FeeKeyMapper, FeeKey> implements FeeKeyService {

    @Autowired
    private FeeKeyMapper feeKeyMapper;
    @Override
    public List<FeeKeyVo> listFeeInfo() {
        return feeKeyMapper.listFeeInfo();
    }
}




