package com.project.lease.model.vo.app;

import com.project.lease.model.entity.ApartmentInfo;
import com.project.lease.model.entity.FacilityInfo;
import com.project.lease.model.entity.LabelInfo;
import com.project.lease.model.vo.graph.GraphVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@Data
@Schema(description = "APP端公寓信息详情")
@AllArgsConstructor
@NoArgsConstructor
public class AppApartmentDetailVo extends ApartmentInfo {

    @Schema(description = "图片列表")
    private List<GraphVo> graphVoList;

    @Schema(description = "标签列表")
    private List<LabelInfo> labelInfoList;

    @Schema(description = "配套列表")
    private List<FacilityInfo> facilityInfoList;

    @Schema(description = "租金最小值")
    private BigDecimal minRent;
}