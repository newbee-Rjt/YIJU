package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.project.lease.model.entity.ViewAppointment;
import com.project.lease.model.vo.app.AppAppointmentItemVo;
import com.project.lease.model.vo.appointment.AppointmentQueryVo;
import com.project.lease.model.vo.appointment.AppointmentVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author HI
* @description 针对表【view_appointment(预约看房信息表)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.ViewAppointment
*/
public interface ViewAppointmentMapper extends BaseMapper<ViewAppointment> {

    IPage<AppointmentVo> pageAppointmentByQuery(IPage<AppointmentVo> page, @Param("vo") AppointmentQueryVo queryVo);

    List<AppAppointmentItemVo> listItemByUserId(Long userId);
}




