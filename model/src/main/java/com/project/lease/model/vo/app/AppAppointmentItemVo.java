package com.project.lease.model.vo.app;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.project.lease.model.enums.AppointmentStatus;
import com.project.lease.model.vo.graph.GraphVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@Data
@Schema(description = "APP端预约看房基本信息")
public class AppAppointmentItemVo {

    @Schema(description = "预约Id")
    private Long id;

    @Schema(description = "预约公寓名称")
    private String apartmentName;

    @Schema(description = "公寓图片列表")
    private List<GraphVo> graphVoList;

    @Schema(description = "预约时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date appointmentTime;

    @Schema(description = "当前预约状态")
    private AppointmentStatus appointmentStatus;
}