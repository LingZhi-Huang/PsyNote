package com.psynote.psynote.dto.request;

import lombok.Data;

/**
 * 知识库创建请求
 */
@Data
public class KbCreateRequest {
    private String courseId;
    private String kbName;
}
