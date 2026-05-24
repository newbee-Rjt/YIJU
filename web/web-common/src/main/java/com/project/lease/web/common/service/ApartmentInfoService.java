package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.ApartmentInfo;
import com.project.lease.model.vo.apartment.ApartmentDetailVo;
import com.project.lease.model.vo.apartment.ApartmentItemVo;
import com.project.lease.model.vo.apartment.ApartmentQueryVo;
import com.project.lease.model.vo.apartment.ApartmentSubmitVo;
import com.project.lease.model.vo.app.AppApartmentDetailVo;
import com.project.lease.model.vo.app.AppApartmentItemVo;

/**
* @author HI
* @description 针对表【apartment_info(公寓信息表)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface ApartmentInfoService extends IService<ApartmentInfo> {

    IPage<ApartmentItemVo> pageApartmentItemByQuery(IPage<ApartmentItemVo> page, ApartmentQueryVo queryVo);
    IPage<ApartmentItemVo> pageApartmentItem(IPage<ApartmentItemVo> page, ApartmentQueryVo queryVo);

    void saveOrUpdateApartment(ApartmentSubmitVo apartmentSubmitVo);

    ApartmentDetailVo getApartmentDetailById(Long id);

    void removeApartmentById(Long id);

    AppApartmentDetailVo getAppApartmentDetailById(Long id);

    AppApartmentItemVo selectApartmentItemVoById(Long id);
}
