package com.psynote.psynote.dto.request;

import lombok.Data;

/**
 * 问答请求
 */
@Data
public class QaRequest {
    private String courseId;
    private String kbId;
    private String question;
}
