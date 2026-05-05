package com.psynote.psynote.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 试题实体
 */
@Data
public class ExamQuestion {
    private String questionId;
    private String courseId;
    private String kbId;
    private String type;
    private String question;
    private String options;
    private String answer;
    private String analysis;
    private LocalDateTime createTime;
}
