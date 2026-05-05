package com.psynote.psynote.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 知识库实体
 */
@Data
public class KnowledgeBase {
    private String kbId;
    private String kbName;
    private String courseId;
    private String userId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
