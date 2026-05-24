package com.project.lease.web.common.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.lease.model.entity.BrowsingHistory;
import com.project.lease.model.vo.history.HistoryItemVo;
import com.project.lease.web.common.mapper.BrowsingHistoryMapper;
import com.project.lease.web.common.service.BrowsingHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
* @author HI
* @description 针对表【browsing_history(浏览历史)】的数据库操作Service实现
* @createDate 2025-07-29 15:48:00
*/
@Service
public class BrowsingHistoryServiceImpl extends ServiceImpl<BrowsingHistoryMapper, BrowsingHistory> implements BrowsingHistoryService {

    @Autowired
    private BrowsingHistoryMapper browsingHistoryMapper;
    @Async
    @Override
    public void saveHistory(Long userId, Long roomId) {
        // 判断这个房间有没有浏览过，如果浏览过，则更新浏览时间，没有则创建
        LambdaQueryWrapper<BrowsingHistory> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(BrowsingHistory::getRoomId,roomId);
        BrowsingHistory browsingHistory = browsingHistoryMapper.selectOne(lambdaQueryWrapper);
        if(browsingHistory!=null){
            // 有则修改浏览时间
            browsingHistory.setBrowseTime(new Date());
            browsingHistoryMapper.updateById(browsingHistory);
        }else{
            BrowsingHistory newBrowsingHistory = new BrowsingHistory();
            newBrowsingHistory.setUserId(userId);
            newBrowsingHistory.setRoomId(roomId);
            newBrowsingHistory.setBrowseTime(new Date());
            browsingHistoryMapper.insert(newBrowsingHistory);
        }
    }

    @Override
    public IPage<HistoryItemVo> pageHistoryItemByUserId(Page<HistoryItemVo> page, Long userId) {
        return browsingHistoryMapper.pageHistoryItemByUserId(page, userId);
    }
}




