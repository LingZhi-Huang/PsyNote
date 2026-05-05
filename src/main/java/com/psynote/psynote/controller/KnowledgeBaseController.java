package com.psynote.psynote.controller;

import com.psynote.psynote.common.Result;
import com.psynote.psynote.dto.request.KbCreateRequest;
import com.psynote.psynote.entity.FileEntity;
import com.psynote.psynote.entity.KnowledgeBase;
import com.psynote.psynote.service.KnowledgeBaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 知识库管理控制器
 */
@Tag(name = "知识库管理模块")
@RestController
@RequestMapping("/api/v1/knowledge")
@RequiredArgsConstructor
public class KnowledgeBaseController {
    
    private final KnowledgeBaseService knowledgeBaseService;
    
    @Operation(summary = "创建知识库")
    @PostMapping("/create")
    public Result<KnowledgeBase> createKnowledgeBase(HttpServletRequest request,
                                                      @RequestBody KbCreateRequest kbRequest) {
        String userId = (String) request.getAttribute("userId");
        KnowledgeBase kb = knowledgeBaseService.createKnowledgeBase(userId, kbRequest);
        return Result.success(kb);
    }
    
    @Operation(summary = "文件上传与解析")
    @PostMapping("/upload")
    public Result<Map<String, Object>> uploadFile(HttpServletRequest request,
                                                   @RequestParam String courseId,
                                                   @RequestParam String kbId,
                                                   @RequestParam MultipartFile file) {
        String userId = (String) request.getAttribute("userId");
        Map<String, Object> result = knowledgeBaseService.uploadFile(userId, courseId, kbId, file);
        return Result.success("上传解析完成", result);
    }
    
    @Operation(summary = "获取知识库文件列表")
    @GetMapping("/file/list")
    public Result<List<FileEntity>> getFileList(@RequestParam String kbId) {
        List<FileEntity> files = knowledgeBaseService.getFileList(kbId);
        return Result.success(files);
    }
    
    @Operation(summary = "删除知识库文件")
    @DeleteMapping("/file/delete/{fileId}")
    public Result<Void> deleteFile(@PathVariable String fileId) {
        knowledgeBaseService.deleteFile(fileId);
        return Result.success();
    }
}
