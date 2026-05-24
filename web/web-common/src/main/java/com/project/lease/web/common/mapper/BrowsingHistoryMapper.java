package com.project.lease.web.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.lease.model.entity.BrowsingHistory;
import com.project.lease.model.vo.history.HistoryItemVo;

/**
* @author HI
* @description 针对表【browsing_history(浏览历史)】的数据库操作Mapper
* @createDate 2025-07-29 15:48:00
* @Entity com.project.lease.model.BrowsingHistory
*/
public interface BrowsingHistoryMapper extends BaseMapper<BrowsingHistory> {

    IPage<HistoryItemVo> pageHistoryItemByUserId(Page<HistoryItemVo> page, Long userId);
}




