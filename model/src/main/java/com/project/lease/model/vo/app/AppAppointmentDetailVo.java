package com.project.lease.model.vo.app;

import com.project.lease.model.entity.ViewAppointment;
import com.project.lease.model.vo.apartment.ApartmentItemVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@Data
@Schema(description = "APP端预约看房详情")
public class AppAppointmentDetailVo extends ViewAppointment {

    @Schema(description = "公寓基本信息")
    private AppApartmentItemVo apartmentItemVo;
}