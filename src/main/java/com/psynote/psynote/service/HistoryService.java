package com.psynote.psynote.service;

import com.psynote.psynote.entity.Collect;
import com.psynote.psynote.entity.QaRecord;

import java.util.List;

/**
 * 历史与收藏服务接口
 */
public interface HistoryService {
    
    /**
     * 获取问答历史
     */
    List<QaRecord> getQaHistory(String userId, String courseId);
    
    /**
     * 添加收藏
     */
    void addCollect(String userId, String type, String targetId);
    
    /**
     * 取消收藏
     */
    void deleteCollect(String collectId);
    
    /**
     * 获取收藏列表
     */
    List<Collect> getCollectList(String userId, String type);
}
