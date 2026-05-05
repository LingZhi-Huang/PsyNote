package com.psynote.psynote.controller;

import com.psynote.psynote.common.Result;
import com.psynote.psynote.dto.request.ExamGenerateRequest;
import com.psynote.psynote.entity.ExamQuestion;
import com.psynote.psynote.service.ExamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 自动出题控制器
 */
@Tag(name = "自动出题模块")
@RestController
@RequestMapping("/api/v1/exam")
@RequiredArgsConstructor
public class ExamController {
    
    private final ExamService examService;
    
    @Operation(summary = "生成试题")
    @PostMapping("/generate")
    public Result<List<ExamQuestion>> generateQuestions(HttpServletRequest request,
                                                         @RequestBody ExamGenerateRequest examRequest) {
        String userId = (String) request.getAttribute("userId");
        List<ExamQuestion> questions = examService.generateQuestions(userId, examRequest);
        return Result.success(questions);
    }
    
    @Operation(summary = "获取题目详情")
    @GetMapping("/detail/{questionId}")
    public Result<ExamQuestion> getQuestionDetail(@PathVariable String questionId) {
        ExamQuestion question = examService.getQuestionDetail(questionId);
        return Result.success(question);
    }
}
