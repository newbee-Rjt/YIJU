package com.project.lease.web.common.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.project.lease.model.entity.BrowsingHistory;
import com.project.lease.model.vo.history.HistoryItemVo;

/**
* @author HI
* @description 针对表【browsing_history(浏览历史)】的数据库操作Service
* @createDate 2025-07-29 15:48:00
*/
public interface BrowsingHistoryService extends IService<BrowsingHistory> {
    void saveHistory(Long userId, Long roomId);

    IPage<HistoryItemVo> pageHistoryItemByUserId(Page<HistoryItemVo> page, Long userId);
}
