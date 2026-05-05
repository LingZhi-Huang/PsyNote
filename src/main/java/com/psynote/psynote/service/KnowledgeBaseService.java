package com.psynote.psynote.service;

import com.psynote.psynote.dto.request.KbCreateRequest;
import com.psynote.psynote.entity.FileEntity;
import com.psynote.psynote.entity.KnowledgeBase;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 知识库服务接口
 */
public interface KnowledgeBaseService {
    
    /**
     * 创建知识库
     */
    KnowledgeBase createKnowledgeBase(String userId, KbCreateRequest request);
    
    /**
     * 上传文件并解析
     */
    Map<String, Object> uploadFile(String userId, String courseId, String kbId, MultipartFile file);
    
    /**
     * 获取知识库文件列表
     */
    List<FileEntity> getFileList(String kbId);
    
    /**
     * 删除知识库文件
     */
    void deleteFile(String fileId);
}
