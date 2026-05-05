package com.psynote.psynote.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 收藏实体
 */
@Data
public class Collect {
    private String collectId;
    private String userId;
    private String type;
    private String targetId;
    private LocalDateTime createTime;
}
