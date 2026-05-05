package com.psynote.psynote.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 问答记录实体
 */
@Data
public class QaRecord {
    private String qaId;
    private String userId;
    private String courseId;
    private String kbId;
    private String question;
    private String answer;
    private Boolean isFound;
    private String sourceList;
    private LocalDateTime createTime;
}
