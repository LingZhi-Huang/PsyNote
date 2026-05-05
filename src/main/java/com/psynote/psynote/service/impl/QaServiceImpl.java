package com.psynote.psynote.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.psynote.psynote.common.ResultCode;
import com.psynote.psynote.dto.request.QaRequest;
import com.psynote.psynote.dto.response.QaResponse;
import com.psynote.psynote.entity.KnowledgeBase;
import com.psynote.psynote.entity.QaRecord;
import com.psynote.psynote.exception.BusinessException;
import com.psynote.psynote.mapper.KnowledgeBaseMapper;
import com.psynote.psynote.mapper.QaRecordMapper;
import com.psynote.psynote.service.QaService;
import com.psynote.psynote.util.IdGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;

/**
 * 问答服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class QaServiceImpl implements QaService {
    
    private final QaRecordMapper qaRecordMapper;
    private final KnowledgeBaseMapper knowledgeBaseMapper;
    private final ObjectMapper objectMapper;
    
    @Override
    public QaResponse ask(String userId, QaRequest request) {
        // 验证知识库是否存在
        KnowledgeBase kb = knowledgeBaseMapper.findByKbId(request.getKbId());
        if (kb == null) {
            throw new BusinessException(ResultCode.KB_NOT_EXIST);
        }
        
        // TODO: 这里应该调用RAG检索和LLM生成答案
        // 目前返回模拟数据
        
        String answer = "这是一个示例答案。在实际应用中，这里会通过RAG检索相关知识库内容，然后由LLM生成答案。";
        Boolean isFound = true;
        
        QaResponse.SourceInfo sourceInfo = QaResponse.SourceInfo.builder()
                .fileName("示例文档.pdf")
                .page(1)
                .content("这是相关的知识片段...")
                .build();
        
        QaResponse response = QaResponse.builder()
                .answer(answer)
                .isFound(isFound)
                .sourceList(Collections.singletonList(sourceInfo))
                .build();
        
        // 保存问答记录
        try {
            QaRecord record = new QaRecord();
            record.setQaId(IdGenerator.generateQaId());
            record.setUserId(userId);
            record.setCourseId(request.getCourseId());
            record.setKbId(request.getKbId());
            record.setQuestion(request.getQuestion());
            record.setAnswer(answer);
            record.setIsFound(isFound);
            record.setSourceList(objectMapper.writeValueAsString(response.getSourceList()));
            
            qaRecordMapper.insert(record);
        } catch (JsonProcessingException e) {
            log.error("保存问答记录失败", e);
        }
        
        return response;
    }
}
