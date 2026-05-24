package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.ViewAppointment;
import com.project.lease.model.vo.app.AppAppointmentDetailVo;
import com.project.lease.model.vo.app.AppAppointmentItemVo;
import com.project.lease.model.vo.appointment.AppointmentQueryVo;
import com.project.lease.model.vo.appointment.AppointmentVo;

import java.util.List;

/**
* @author HI
* @description 针对表【view_appointment(预约看房信息表)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface ViewAppointmentService extends IService<ViewAppointment> {

    IPage<AppointmentVo> pageAppointmentByQuery(IPage<AppointmentVo> page, AppointmentQueryVo queryVo);

    List<AppAppointmentItemVo> listItemByUserId(Long userId);

    AppAppointmentDetailVo getDetailById(Long id);
}
