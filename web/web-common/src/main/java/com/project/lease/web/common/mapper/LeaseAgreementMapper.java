package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.project.lease.model.entity.LeaseAgreement;
import com.project.lease.model.vo.agreement.AgreementQueryVo;
import com.project.lease.model.vo.agreement.AgreementVo;
import com.project.lease.model.vo.app.AppAgreementItemVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author HI
* @description 针对表【lease_agreement(租约信息表)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.LeaseAgreement
*/
public interface LeaseAgreementMapper extends BaseMapper<LeaseAgreement> {

    IPage<AgreementVo> pageAgreementByQuery(IPage<AgreementVo> page, @Param("vo") AgreementQueryVo queryVo);

    List<AppAgreementItemVo> listItemByPhone(String phone);
}




