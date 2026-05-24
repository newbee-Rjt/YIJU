package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.project.lease.model.entity.ApartmentInfo;
import com.project.lease.model.vo.apartment.ApartmentItemVo;
import com.project.lease.model.vo.apartment.ApartmentQueryVo;
import org.apache.ibatis.annotations.Param;

/**
* @author HI
* @description 针对表【apartment_info(公寓信息表)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.ApartmentInfo
*/
public interface ApartmentInfoMapper extends BaseMapper<ApartmentInfo> {

    IPage<ApartmentItemVo> pageApartmentItemByQuery(IPage<ApartmentItemVo> page, @Param("vo") ApartmentQueryVo queryVo);
}




