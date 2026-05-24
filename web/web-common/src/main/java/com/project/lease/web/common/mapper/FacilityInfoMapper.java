package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.project.lease.model.entity.FacilityInfo;

import java.util.List;

/**
* @author HI
* @description 针对表【facility_info(配套信息表)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.FacilityInfo
*/
public interface FacilityInfoMapper extends BaseMapper<FacilityInfo> {

    List<FacilityInfo> selectListByApartmentId(Long id);

    List<FacilityInfo> selectListByRoomId(Long roomId);
}




