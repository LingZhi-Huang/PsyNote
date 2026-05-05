package com.psynote.psynote.service;

import com.psynote.psynote.dto.request.QaRequest;
import com.psynote.psynote.dto.response.QaResponse;

/**
 * 问答服务接口
 */
public interface QaService {
    
    /**
     * 普通问答
     */
    QaResponse ask(String userId, QaRequest request);
}
