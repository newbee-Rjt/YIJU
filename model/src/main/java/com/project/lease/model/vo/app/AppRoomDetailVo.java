package com.project.lease.model.vo.app;

import com.project.lease.model.vo.fee.FeeValueVo;
import com.project.lease.model.vo.room.RoomDetailVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @Author:HI
 * @createTime:2025-08-03
 */
@Data
@Schema(description = "APP房间详情")
public class AppRoomDetailVo extends RoomDetailVo{

    @Schema(description = "所属公寓信息")
    private AppApartmentItemVo appApartmentItemVo;

    @Schema(description = "杂费列表")
    private List<FeeValueVo> feeValueVoList;
}