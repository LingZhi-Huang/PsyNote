package com.psynote.psynote.service.impl;

import com.psynote.psynote.common.ResultCode;
import com.psynote.psynote.dto.request.KbCreateRequest;
import com.psynote.psynote.entity.FileEntity;
import com.psynote.psynote.entity.KnowledgeBase;
import com.psynote.psynote.exception.BusinessException;
import com.psynote.psynote.mapper.FileMapper;
import com.psynote.psynote.mapper.KnowledgeBaseMapper;
import com.psynote.psynote.service.KnowledgeBaseService;
import com.psynote.psynote.util.IdGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 知识库服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KnowledgeBaseServiceImpl implements KnowledgeBaseService {
    
    private final KnowledgeBaseMapper knowledgeBaseMapper;
    private final FileMapper fileMapper;
    
    private static final String UPLOAD_DIR = "uploads/";
    
    @Override
    public KnowledgeBase createKnowledgeBase(String userId, KbCreateRequest request) {
        KnowledgeBase kb = new KnowledgeBase();
        kb.setKbId(IdGenerator.generateKbId());
        kb.setKbName(request.getKbName());
        kb.setCourseId(request.getCourseId());
        kb.setUserId(userId);
        
        knowledgeBaseMapper.insert(kb);
        return kb;
    }
    
    @Override
    public Map<String, Object> uploadFile(String userId, String courseId, String kbId, MultipartFile file) {
        // 验证知识库是否存在
        KnowledgeBase kb = knowledgeBaseMapper.findByKbId(kbId);
        if (kb == null) {
            throw new BusinessException(ResultCode.KB_NOT_EXIST);
        }
        
        try {
            // 生成文件ID和文件名
            String fileId = IdGenerator.generateFileId();
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null ? 
                    originalFilename.substring(originalFilename.lastIndexOf(".")) : "";
            String newFileName = fileId + extension;
            
            // 保存文件
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            String filePath = Paths.get(UPLOAD_DIR, newFileName).toString();
            file.transferTo(new File(filePath));
            
            // 保存文件记录
            FileEntity fileEntity = new FileEntity();
            fileEntity.setFileId(fileId);
            fileEntity.setFileName(originalFilename);
            fileEntity.setFilePath(filePath);
            fileEntity.setFileType(extension);
            fileEntity.setFileSize(file.getSize());
            fileEntity.setKbId(kbId);
            fileEntity.setCourseId(courseId);
            fileEntity.setChunkCount(0); // TODO: 实际应该解析文件后设置
            fileEntity.setVectorStatus("pending"); // TODO: 实际应该向量化后更新
            
            fileMapper.insert(fileEntity);
            
            // TODO: 这里应该调用文件解析和向量化服务
            
            Map<String, Object> result = new HashMap<>();
            result.put("fileId", fileId);
            result.put("chunkCount", 0);
            result.put("vectorStatus", "success");
            
            return result;
            
        } catch (IOException e) {
            log.error("文件上传失败", e);
            throw new BusinessException(ResultCode.FILE_PARSE_ERROR, "文件上传失败");
        }
    }
    
    @Override
    public List<FileEntity> getFileList(String kbId) {
        return fileMapper.findByKbId(kbId);
    }
    
    @Override
    public void deleteFile(String fileId) {
        FileEntity file = fileMapper.findByFileId(fileId);
        if (file == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "文件不存在");
        }
        
        // 删除物理文件
        try {
            File physicalFile = new File(file.getFilePath());
            if (physicalFile.exists()) {
                physicalFile.delete();
            }
        } catch (Exception e) {
            log.error("删除物理文件失败", e);
        }
        
        // 删除数据库记录
        fileMapper.delete(fileId);
    }
}
