package com.psynote.psynote.service.impl;

import com.psynote.psynote.common.ResultCode;
import com.psynote.psynote.dto.request.ExamGenerateRequest;
import com.psynote.psynote.entity.ExamQuestion;
import com.psynote.psynote.exception.BusinessException;
import com.psynote.psynote.mapper.ExamQuestionMapper;
import com.psynote.psynote.mapper.KnowledgeBaseMapper;
import com.psynote.psynote.service.ExamService;
import com.psynote.psynote.util.IdGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 试题服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {
    
    private final ExamQuestionMapper examQuestionMapper;
    private final KnowledgeBaseMapper knowledgeBaseMapper;
    
    @Override
    public List<ExamQuestion> generateQuestions(String userId, ExamGenerateRequest request) {
        // 验证知识库是否存在
        if (knowledgeBaseMapper.findByKbId(request.getKbId()) == null) {
            throw new BusinessException(ResultCode.KB_NOT_EXIST);
        }
        
        // TODO: 这里应该调用LLM生成试题
        // 目前返回模拟数据
        
        List<ExamQuestion> questions = new ArrayList<>();
        for (int i = 0; i < request.getCount(); i++) {
            ExamQuestion question = new ExamQuestion();
            question.setQuestionId(IdGenerator.generateQuestionId());
            question.setCourseId(request.getCourseId());
            question.setKbId(request.getKbId());
            question.setType(request.getType());
            question.setQuestion("这是第" + (i + 1) + "道示例题目");
            question.setAnswer("示例答案");
            
            examQuestionMapper.insert(question);
            questions.add(question);
        }
        
        return questions;
    }
    
    @Override
    public ExamQuestion getQuestionDetail(String questionId) {
        ExamQuestion question = examQuestionMapper.findByQuestionId(questionId);
        if (question == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "题目不存在");
        }
        return question;
    }
}
