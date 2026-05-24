package com.project.lease.model.vo.app;

import com.project.lease.model.entity.ApartmentInfo;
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
@Schema(description = "App端公寓信息")
@AllArgsConstructor
@NoArgsConstructor
public class AppApartmentItemVo extends ApartmentInfo {

    private List<LabelInfo> labelInfoList;

    private List<GraphVo> graphVoList;

    private BigDecimal minRent;
}