package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.*;
import com.project.lease.model.enums.ItemType;
import com.project.lease.model.vo.agreement.AgreementQueryVo;
import com.project.lease.model.vo.agreement.AgreementVo;
import com.project.lease.model.vo.app.AppAgreementDetailVo;
import com.project.lease.model.vo.app.AppAgreementItemVo;
import com.project.lease.model.vo.graph.GraphVo;
import com.project.lease.web.common.mapper.*;
import com.project.lease.web.common.service.LeaseAgreementService;
import com.project.lease.web.common.service.*;
import com.project.lease.web.common.mapper.*;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author HI
 * @description 针对表【lease_agreement(租约信息表)】的数据库操作Service实现
 * @createDate 2025-07-29 15:48:00
 */
@Service
public class LeaseAgreementServiceImpl extends ServiceImpl<LeaseAgreementMapper, LeaseAgreement> implements LeaseAgreementService {

    @Autowired
    private LeaseAgreementMapper leaseAgreementMapper;
    @Autowired
    private ApartmentInfoMapper apartmentInfoMapper;
    @Autowired
    private RoomInfoMapper roomInfoMapper;
    @Autowired
    private PaymentTypeMapper paymentTypeMapper;
    @Autowired
    private LeaseTermMapper leaseTermMapper;
    @Autowired
    private GraphInfoMapper graphInfoMapper;
    @Override
    public IPage<AgreementVo> pageAgreementByQuery(IPage<AgreementVo> page, AgreementQueryVo queryVo) {
        return leaseAgreementMapper.pageAgreementByQuery(page, queryVo);
    }

    @Override
    public AgreementVo getAgreementById(Long id) {
        // 查询租约信息
        LeaseAgreement leaseAgreement = leaseAgreementMapper.selectById(id);
        if(leaseAgreement == null){
            return null;
        }
        // 查询签约公寓信息
        ApartmentInfo apartmentInfo = apartmentInfoMapper.selectById(leaseAgreement.getApartmentId());
        // 查询签约房间信息
        RoomInfo roomInfo = roomInfoMapper.selectById(leaseAgreement.getRoomId());
        // 查询支付方式
        PaymentType paymentType = paymentTypeMapper.selectById(leaseAgreement.getPaymentTypeId());

        // 查询租期
        LeaseTerm leaseTerm = leaseTermMapper.selectById(leaseAgreement.getLeaseTermId());

        AgreementVo agreementVo = new AgreementVo();
        BeanUtils.copyProperties(leaseAgreement,agreementVo);
        agreementVo.setApartmentInfo(apartmentInfo);
        agreementVo.setRoomInfo(roomInfo);
        agreementVo.setPaymentType(paymentType);
        agreementVo.setLeaseTerm(leaseTerm);
        return agreementVo;
    }

    @Override
    public List<AppAgreementItemVo> listItemByPhone(String phone) {
        return leaseAgreementMapper.listItemByPhone(phone);
    }

    @Override
    public AppAgreementDetailVo getDetailById(Long id) {
        // 得到租约信息
        LeaseAgreement leaseAgreement = leaseAgreementMapper.selectById(id);
        if(leaseAgreement == null){
            return null;
        }
        // 得到公寓名称
        ApartmentInfo apartmentInfo = apartmentInfoMapper.selectById(leaseAgreement.getApartmentId());
        // 得到公寓图片列表
        List<GraphVo> apartmentmentGraphVoList = graphInfoMapper.selectListByItemTypeAndId(ItemType.APARTMENT, leaseAgreement.getApartmentId());

        // 得到房间号以及房间图片列表
        RoomInfo roomInfo = roomInfoMapper.selectById(leaseAgreement.getRoomId());
        //得到房间图片列表
        List<GraphVo> roomGraphVoList = graphInfoMapper.selectListByItemTypeAndId(ItemType.ROOM, leaseAgreement.getRoomId());

        // 得到支付方式
        PaymentType paymentType = paymentTypeMapper.selectById(leaseAgreement.getPaymentTypeId());

        // 得到租期信息
        LeaseTerm leaseTerm = leaseTermMapper.selectById(leaseAgreement.getLeaseTermId());


        AppAgreementDetailVo appAgreementDetailVo = new AppAgreementDetailVo();
        BeanUtils.copyProperties(leaseAgreement,appAgreementDetailVo);
        //设置属性值
        appAgreementDetailVo.setApartmentName(apartmentInfo.getName());
        appAgreementDetailVo.setApartmentGraphVoList(apartmentmentGraphVoList);
        appAgreementDetailVo.setRoomNumber(roomInfo.getRoomNumber());
        appAgreementDetailVo.setRoomGraphVoList(roomGraphVoList);
        appAgreementDetailVo.setPaymentTypeName(paymentType.getName());
        appAgreementDetailVo.setLeaseTermMonthCount(leaseTerm.getMonthCount());
        appAgreementDetailVo.setLeaseTermUnit(leaseTerm.getUnit());
        return appAgreementDetailVo;
    }
}




