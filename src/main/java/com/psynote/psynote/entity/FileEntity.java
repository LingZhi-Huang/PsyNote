package com.psynote.psynote.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 文件实体
 */
@Data
public class FileEntity {
    private String fileId;
    private String fileName;
    private String filePath;
    private String fileType;
    private Long fileSize;
    private String kbId;
    private String courseId;
    private Integer chunkCount;
    private String vectorStatus;
    private LocalDateTime uploadTime;
    private LocalDateTime updateTime;
}
