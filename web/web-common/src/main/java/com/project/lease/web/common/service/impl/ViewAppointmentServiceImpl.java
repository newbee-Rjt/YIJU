package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.ViewAppointment;
import com.project.lease.model.vo.app.AppApartmentDetailVo;
import com.project.lease.model.vo.app.AppApartmentItemVo;
import com.project.lease.model.vo.app.AppAppointmentDetailVo;
import com.project.lease.model.vo.app.AppAppointmentItemVo;
import com.project.lease.model.vo.appointment.AppointmentQueryVo;
import com.project.lease.model.vo.appointment.AppointmentVo;
import com.project.lease.web.common.mapper.ViewAppointmentMapper;
import com.project.lease.web.common.service.ApartmentInfoService;
import com.project.lease.web.common.service.ViewAppointmentService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author HI
 * @description 针对表【view_appointment(预约看房信息表)】的数据库操作Service实现
 * @createDate 2025-07-29 15:48:00
 */
@Service
public class ViewAppointmentServiceImpl extends ServiceImpl<ViewAppointmentMapper, ViewAppointment> implements ViewAppointmentService {

    @Autowired
    private ViewAppointmentMapper viewAppointmentMapper;

    @Autowired
    private ApartmentInfoService apartmentInfoService;
    @Override
    public IPage<AppointmentVo> pageAppointmentByQuery(IPage<AppointmentVo> page, AppointmentQueryVo queryVo) {
        return viewAppointmentMapper.pageAppointmentByQuery(page, queryVo);
    }

    @Override
    public List<AppAppointmentItemVo> listItemByUserId(Long userId) {
        return viewAppointmentMapper.listItemByUserId(userId);
    }

    @Override
    public AppAppointmentDetailVo getDetailById(Long id) {
        ViewAppointment viewAppointment = this.getById(id);
        // 获取公寓基本信息
        AppApartmentItemVo apartmentItemVo =  apartmentInfoService.selectApartmentItemVoById(viewAppointment.getApartmentId());
        AppAppointmentDetailVo appAppointmentDetailVo = new AppAppointmentDetailVo();
        BeanUtils.copyProperties(viewAppointment,appAppointmentDetailVo);
        appAppointmentDetailVo.setApartmentItemVo(apartmentItemVo);
        return appAppointmentDetailVo;
    }
}




