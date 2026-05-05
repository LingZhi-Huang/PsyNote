package com.psynote.psynote.controller;

import com.psynote.psynote.common.Result;
import com.psynote.psynote.dto.request.QaRequest;
import com.psynote.psynote.dto.response.QaResponse;
import com.psynote.psynote.service.QaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * RAG智能问答控制器
 */
@Tag(name = "RAG智能问答模块")
@RestController
@RequestMapping("/api/v1/qa")
@RequiredArgsConstructor
public class QaController {
    
    private final QaService qaService;
    
    @Operation(summary = "普通问答")
    @PostMapping("/ask")
    public Result<QaResponse> ask(HttpServletRequest request, @RequestBody QaRequest qaRequest) {
        String userId = (String) request.getAttribute("userId");
        QaResponse response = qaService.ask(userId, qaRequest);
        return Result.success(response);
    }
    
    // TODO: 实现流式问答(SSE)
    // @Operation(summary = "流式问答")
    // @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    // public SseEmitter streamAsk(HttpServletRequest request, @RequestBody QaRequest qaRequest) {
    //     // 实现SSE流式响应
    // }
}
