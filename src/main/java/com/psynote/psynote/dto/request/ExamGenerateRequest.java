package com.psynote.psynote.dto.request;

import lombok.Data;

/**
 * 试题生成请求
 */
@Data
public class ExamGenerateRequest {
    private String courseId;
    private String kbId;
    private String type;
    private Integer count;
}
