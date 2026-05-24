package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.common.exception.LeaseException;
import com.project.lease.common.result.ResultCodeEnum;
import com.project.lease.model.entity.*;
import com.project.lease.model.enums.ItemType;
import com.project.lease.model.vo.apartment.ApartmentDetailVo;
import com.project.lease.model.vo.apartment.ApartmentItemVo;
import com.project.lease.model.vo.apartment.ApartmentQueryVo;
import com.project.lease.model.vo.apartment.ApartmentSubmitVo;
import com.project.lease.model.vo.app.AppApartmentDetailVo;
import com.project.lease.model.vo.app.AppApartmentItemVo;
import com.project.lease.model.vo.app.AppAppointmentDetailVo;
import com.project.lease.model.vo.fee.FeeValueVo;
import com.project.lease.model.vo.graph.GraphVo;
import com.project.lease.web.common.mapper.*;
import com.project.lease.web.common.service.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author HI
 * @description 针对表【apartment_info(公寓信息表)】的数据库操作Service实现
 * @createDate 2025-07-29 15:48:00
 */
@Service
public class ApartmentInfoServiceImpl extends ServiceImpl<ApartmentInfoMapper, ApartmentInfo> implements ApartmentInfoService {

    @Autowired
    private ApartmentInfoMapper apartmentInfoMapper;

    @Autowired
    private RoomInfoService roomInfoService;
    @Autowired
    private LeaseAgreementService leaseAgreementService;
    @Autowired
    private ApartmentFacilityService facilityService;

    @Autowired
    private ApartmentLabelService labelService;
    @Autowired
    private ApartmentFeeValueService feeValueService;
    @Autowired
    private GraphInfoService graphInfoService;

    @Autowired
    private LabelInfoMapper labelInfoMapper;
    @Autowired
    private FeeValueMapper feeValueMapper;

    @Autowired
    private FacilityInfoMapper facilityInfoMapper;

    @Autowired
    private GraphInfoMapper graphInfoMapper;

    @Autowired
    private RoomInfoMapper roomInfoMapper;
    @Override
    public IPage<ApartmentItemVo> pageApartmentItemByQuery(IPage<ApartmentItemVo> page, ApartmentQueryVo queryVo) {
        // 查询
        return apartmentInfoMapper.pageApartmentItemByQuery(page,queryVo);
    }


    @Override
    public IPage<ApartmentItemVo> pageApartmentItem(IPage<ApartmentItemVo> page, ApartmentQueryVo queryVo) {
        IPage<ApartmentItemVo> returnPage = new Page<>(page.getCurrent(),page.getSize());
        // 查询
        List<ApartmentItemVo> apartmentItemVoList = new ArrayList<>();
        // 查到公寓信息
        IPage<ApartmentInfo> apartmentInfoIPageParam = new Page<>(page.getCurrent(),page.getSize());
        LambdaQueryWrapper<ApartmentInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(queryVo.getProvinceId()!=null,ApartmentInfo::getProvinceId,queryVo.getProvinceId())
                        .eq(queryVo.getCityId()!=null,ApartmentInfo::getCityId,queryVo.getCityId())
                        .eq(queryVo.getDistrictId()!=null,ApartmentInfo::getDistrictId,queryVo.getDistrictId())
                .eq(ApartmentInfo::getIsRelease,1);

        IPage<ApartmentInfo> apartmentInfoIPage = apartmentInfoMapper.selectPage(apartmentInfoIPageParam, lambdaQueryWrapper);

        BeanUtils.copyProperties(apartmentInfoIPage,returnPage);
        // 遍历 apartmentInfoIPageList
        List<ApartmentInfo> apartmentInfoList = apartmentInfoIPage.getRecords();

        //遍历
        for (ApartmentInfo apartmentInfo : apartmentInfoList) {
            ApartmentItemVo apartmentItemVo = new ApartmentItemVo();
            BeanUtils.copyProperties(apartmentInfo,apartmentItemVo);
            // 然后得到该公寓的总房间数，和空余房间

            LambdaQueryWrapper<RoomInfo> roomInfoLambdaQueryWrapper = new LambdaQueryWrapper<>();
            roomInfoLambdaQueryWrapper.eq(RoomInfo::getIsRelease,1)
                                        .eq(RoomInfo::getApartmentId,apartmentInfo.getId())
                                    .groupBy(RoomInfo::getApartmentId);
            long totalCount = roomInfoService.count(roomInfoLambdaQueryWrapper);
            apartmentItemVo.setTotalRoomCount(totalCount);

            // 间接得到空闲的房间数，就是totalCount - 已签约的房间
            // 1:签约待确认，2:已签约，3:已取消，4:已到期，5:退租待确认，6:已退租，7:续约待确认）
            // 针对这些情况，2、5、7不算空闲期。
            LambdaQueryWrapper<LeaseAgreement> leaseAgreementLambdaQueryWrapper = new LambdaQueryWrapper<>();
            leaseAgreementLambdaQueryWrapper
                            .in(LeaseAgreement::getStatus,2,5,7)
                                    .groupBy(LeaseAgreement::getApartmentId);

            long checkedCount = leaseAgreementService.count(leaseAgreementLambdaQueryWrapper);
            long noCheckCount = (totalCount-checkedCount) <0 ? 0 : totalCount-checkedCount;

            apartmentItemVo.setFreeRoomCount(noCheckCount);
            apartmentItemVo.setTotalRoomCount(totalCount);
            apartmentItemVoList.add(apartmentItemVo);
        }
        returnPage.setRecords(apartmentItemVoList);
        return returnPage;
    }

    @Override
    public void saveOrUpdateApartment(ApartmentSubmitVo apartmentSubmitVo) {
        // 判断是新增还是修改
        boolean isUpdate = apartmentSubmitVo.getId() != null;
        super.saveOrUpdate(apartmentSubmitVo);
        if(isUpdate){
            // 如果是修改就删除原有的信息
            // 删除配套信息
            LambdaQueryWrapper<ApartmentFacility> facilityLambdaQueryWrapper = new LambdaQueryWrapper<>();
            facilityLambdaQueryWrapper.eq(ApartmentFacility::getApartmentId,apartmentSubmitVo.getId());
            facilityService.remove(facilityLambdaQueryWrapper);
            // 删除标签信息
            LambdaQueryWrapper<ApartmentLabel> labelLambdaQueryWrapper = new LambdaQueryWrapper<>();
            labelLambdaQueryWrapper.eq(ApartmentLabel::getApartmentId,apartmentSubmitVo.getId());
            labelService.remove(labelLambdaQueryWrapper);

            // 删除杂费值信息
            LambdaQueryWrapper<ApartmentFeeValue> feeValueLambdaQueryWrapper = new LambdaQueryWrapper<>();
            feeValueLambdaQueryWrapper.eq(ApartmentFeeValue::getApartmentId,apartmentSubmitVo.getId());
            feeValueService.remove(feeValueLambdaQueryWrapper);
            // 删除图片信息
            LambdaQueryWrapper<GraphInfo> graphInfoLambdaQueryWrapper = new LambdaQueryWrapper<>();
            graphInfoLambdaQueryWrapper.eq(GraphInfo::getItemType, ItemType.APARTMENT);
            graphInfoLambdaQueryWrapper.eq(GraphInfo::getItemId,apartmentSubmitVo.getId());
            graphInfoService.remove(graphInfoLambdaQueryWrapper);
        }

        // 开始增加数据
        // 插入配套信息
        List<Long> facilityInfoIds = apartmentSubmitVo.getFacilityInfoIds();
        if(!CollectionUtils.isEmpty(facilityInfoIds)){
            // 不是空的，就遍历添加数据
            List<ApartmentFacility> facilityList = new ArrayList<>();
            for (Long facilityInfoId : facilityInfoIds) {
                ApartmentFacility apartmentFacility = new ApartmentFacility(apartmentSubmitVo.getId(),facilityInfoId);
                facilityList.add(apartmentFacility);
            }
            facilityService.saveBatch(facilityList);
        }
        // 插入标签信息
        List<Long> labelIds = apartmentSubmitVo.getLabelIds();
        if(!CollectionUtils.isEmpty(labelIds)){
            // 不是空的就遍历添加数据
            List<ApartmentLabel> labelList = new ArrayList<>();
            for (Long labelId : labelIds) {
                ApartmentLabel apartmentLabel = new ApartmentLabel(apartmentSubmitVo.getId(),labelId);
                labelList.add(apartmentLabel);
            }
            labelService.saveBatch(labelList);
        }

        // 插入杂费值信息
        List<Long> feeValueIds = apartmentSubmitVo.getFeeValueIds();
        if(!CollectionUtils.isEmpty(feeValueIds)){
            // 不是空的就遍历添加数据
            List<ApartmentFeeValue> feeValueList = new ArrayList<>();
            for (Long feeValueId : feeValueIds) {
                ApartmentFeeValue apartmentFeeValue = new ApartmentFeeValue(apartmentSubmitVo.getId(),feeValueId);
                feeValueList.add(apartmentFeeValue);
            }
            feeValueService.saveBatch(feeValueList);
        }


        // 插入图片信息
        List<GraphVo> graphVoList = apartmentSubmitVo.getGraphVoList();
        if(!CollectionUtils.isEmpty(graphVoList)){
            // 不是空的就遍历添加数据
            List<GraphInfo> graphInfoList = new ArrayList<>();
            for (GraphVo graphVo : graphVoList) {
                GraphInfo graphInfo = new GraphInfo();
                graphInfo.setName(graphVo.getName());
                graphInfo.setUrl(graphInfo.getUrl());
                graphInfo.setItemType(ItemType.APARTMENT);
                graphInfo.setItemId(apartmentSubmitVo.getId());
                graphInfoList.add(graphInfo);
            }
            graphInfoService.saveBatch(graphInfoList);
        }
    }

    @Override
    public ApartmentDetailVo getApartmentDetailById(Long id) {

        //1.查询ApartmentInfo
        ApartmentInfo apartmentInfo = this.getById(id);
        if (apartmentInfo == null) {
            return null;
        }

        //2.查询GraphInfo
        List<GraphVo> graphVoList = graphInfoMapper.selectListByItemTypeAndId(ItemType.APARTMENT, id);

        //3.查询LabelInfo
        List<LabelInfo> labelInfoList = labelInfoMapper.selectListByApartmentId(id);

        //4.查询FacilityInfo
        List<FacilityInfo> facilityInfoList = facilityInfoMapper.selectListByApartmentId(id);

        //5.查询FeeValue
        List<FeeValueVo> feeValueVoList = feeValueMapper.selectListByApartmentId(id);

        ApartmentDetailVo adminApartmentDetailVo = new ApartmentDetailVo();

        BeanUtils.copyProperties(apartmentInfo, adminApartmentDetailVo);

        adminApartmentDetailVo.setGraphVoList(graphVoList);
        adminApartmentDetailVo.setLabelInfoList(labelInfoList);
        adminApartmentDetailVo.setFacilityInfoList(facilityInfoList);
        adminApartmentDetailVo.setFeeValueVoList(feeValueVoList);

        return adminApartmentDetailVo;
    }

    @Override
    public void removeApartmentById(Long id) {

        LambdaQueryWrapper<RoomInfo> roomQueryWrapper = new LambdaQueryWrapper<>();
        roomQueryWrapper.eq(RoomInfo::getApartmentId, id);
        Long count = roomInfoMapper.selectCount(roomQueryWrapper);
        if (count > 0) {
            throw new LeaseException(ResultCodeEnum.ADMIN_APARTMENT_DELETE_ERROR);
        }

        //1.删除GraphInfo
        LambdaQueryWrapper<GraphInfo> graphQueryWrapper = new LambdaQueryWrapper<>();
        graphQueryWrapper.eq(GraphInfo::getItemType, ItemType.APARTMENT);
        graphQueryWrapper.eq(GraphInfo::getItemId, id);
        graphInfoService.remove(graphQueryWrapper);

        //2.删除ApartmentLabel
        LambdaQueryWrapper<ApartmentLabel> labelQueryWrapper = new LambdaQueryWrapper<>();
        labelQueryWrapper.eq(ApartmentLabel::getApartmentId, id);
        labelService.remove(labelQueryWrapper);

        //3.删除ApartmentFacility
        LambdaQueryWrapper<ApartmentFacility> facilityQueryWrapper = new LambdaQueryWrapper<>();
        facilityQueryWrapper.eq(ApartmentFacility::getApartmentId, id);
        facilityService.remove(facilityQueryWrapper);

        //4.删除ApartmentFeeValue
        LambdaQueryWrapper<ApartmentFeeValue> feeQueryWrapper = new LambdaQueryWrapper<>();
        feeQueryWrapper.eq(ApartmentFeeValue::getApartmentId, id);
        feeValueService.remove(feeQueryWrapper);

        super.removeById(id);
    }

    @Override
    public AppApartmentDetailVo getAppApartmentDetailById(Long id) {
        ApartmentDetailVo apartmentDetailById = this.getApartmentDetailById(id);

        AppApartmentDetailVo appApartmentDetailVo = new AppApartmentDetailVo();
        BeanUtils.copyProperties(apartmentDetailById,appApartmentDetailVo);

        // 设置最小值
        LambdaQueryWrapper<RoomInfo> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(RoomInfo::getApartmentId,id)
                .select(RoomInfo::getRent) // 只查询租金字段
                .orderByAsc(RoomInfo::getRent)// 租金从小到大升序
                .last("LIMIT 1"); // 只要一条记录
        RoomInfo roomInfo = roomInfoMapper.selectOne(lambdaQueryWrapper);
        appApartmentDetailVo.setMinRent(roomInfo.getRent());
        return appApartmentDetailVo;
    }

    @Override
    public AppApartmentItemVo selectApartmentItemVoById(Long id) {
        AppApartmentDetailVo appApartmentDetailById = this.getAppApartmentDetailById(id);
        System.out.println(appApartmentDetailById.getIntroduction());
        AppApartmentItemVo apartmentItemVo = new AppApartmentItemVo();
        BeanUtils.copyProperties(appApartmentDetailById,apartmentItemVo);
        return apartmentItemVo;
    }
}




