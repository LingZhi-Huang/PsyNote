package com.psynote.psynote.service;

import com.psynote.psynote.dto.request.ExamGenerateRequest;
import com.psynote.psynote.entity.ExamQuestion;

import java.util.List;

/**
 * 试题服务接口
 */
public interface ExamService {
    
    /**
     * 生成试题
     */
    List<ExamQuestion> generateQuestions(String userId, ExamGenerateRequest request);
    
    /**
     * 获取题目详情
     */
    ExamQuestion getQuestionDetail(String questionId);
}
