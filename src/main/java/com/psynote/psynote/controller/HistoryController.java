package com.psynote.psynote.controller;

import com.psynote.psynote.common.Result;
import com.psynote.psynote.entity.Collect;
import com.psynote.psynote.entity.QaRecord;
import com.psynote.psynote.service.HistoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 历史记录与收藏控制器
 */
@Tag(name = "历史记录与收藏模块")
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class HistoryController {
    
    private final HistoryService historyService;
    
    @Operation(summary = "获取问答历史")
    @GetMapping("/history/qa")
    public Result<List<QaRecord>> getQaHistory(HttpServletRequest request,
                                                @RequestParam String courseId) {
        String userId = (String) request.getAttribute("userId");
        List<QaRecord> history = historyService.getQaHistory(userId, courseId);
        return Result.success(history);
    }
    
    @Operation(summary = "添加收藏")
    @PostMapping("/collect/add")
    public Result<Void> addCollect(HttpServletRequest request,
                                    @RequestBody Map<String, String> params) {
        String userId = (String) request.getAttribute("userId");
        String type = params.get("type");
        String targetId = params.get("targetId");
        historyService.addCollect(userId, type, targetId);
        return Result.success();
    }
    
    @Operation(summary = "取消收藏")
    @DeleteMapping("/collect/delete/{collectId}")
    public Result<Void> deleteCollect(@PathVariable String collectId) {
        historyService.deleteCollect(collectId);
        return Result.success();
    }
    
    @Operation(summary = "收藏列表")
    @GetMapping("/collect/list")
    public Result<List<Collect>> getCollectList(HttpServletRequest request,
                                                 @RequestParam(required = false) String type) {
        String userId = (String) request.getAttribute("userId");
        List<Collect> collects = historyService.getCollectList(userId, type);
        return Result.success(collects);
    }
}
