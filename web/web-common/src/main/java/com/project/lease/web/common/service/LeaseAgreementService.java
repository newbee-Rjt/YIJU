package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.LeaseAgreement;
import com.project.lease.model.vo.agreement.AgreementQueryVo;
import com.project.lease.model.vo.agreement.AgreementVo;
import com.project.lease.model.vo.app.AppAgreementDetailVo;
import com.project.lease.model.vo.app.AppAgreementItemVo;

import java.util.List;

/**
* @author HI
* @description 针对表【lease_agreement(租约信息表)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface LeaseAgreementService extends IService<LeaseAgreement> {

    IPage<AgreementVo> pageAgreementByQuery(IPage<AgreementVo> page, AgreementQueryVo queryVo);

    AgreementVo getAgreementById(Long id);

    List<AppAgreementItemVo> listItemByPhone(String phone);

    AppAgreementDetailVo getDetailById(Long id);
}
