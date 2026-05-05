package com.psynote.psynote.service.impl;

import com.psynote.psynote.common.ResultCode;
import com.psynote.psynote.entity.Collect;
import com.psynote.psynote.entity.QaRecord;
import com.psynote.psynote.exception.BusinessException;
import com.psynote.psynote.mapper.CollectMapper;
import com.psynote.psynote.mapper.QaRecordMapper;
import com.psynote.psynote.service.HistoryService;
import com.psynote.psynote.util.IdGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 历史与收藏服务实现
 */
@Service
@RequiredArgsConstructor
public class HistoryServiceImpl implements HistoryService {
    
    private final QaRecordMapper qaRecordMapper;
    private final CollectMapper collectMapper;
    
    @Override
    public List<QaRecord> getQaHistory(String userId, String courseId) {
        return qaRecordMapper.findByUserIdAndCourseId(userId, courseId);
    }
    
    @Override
    public void addCollect(String userId, String type, String targetId) {
        Collect collect = new Collect();
        collect.setCollectId(IdGenerator.generateCollectId());
        collect.setUserId(userId);
        collect.setType(type);
        collect.setTargetId(targetId);
        
        collectMapper.insert(collect);
    }
    
    @Override
    public void deleteCollect(String collectId) {
        Collect collect = collectMapper.findByCollectId(collectId);
        if (collect == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "收藏记录不存在");
        }
        
        collectMapper.delete(collectId);
    }
    
    @Override
    public List<Collect> getCollectList(String userId, String type) {
        return collectMapper.findByUserIdAndType(userId, type);
    }
}
