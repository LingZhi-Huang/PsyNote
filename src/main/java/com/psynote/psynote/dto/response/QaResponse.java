package com.psynote.psynote.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 问答响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QaResponse {
    private String answer;
    private Boolean isFound;
    private List<SourceInfo> sourceList;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SourceInfo {
        private String fileName;
        private Integer page;
        private String content;
    }
}
