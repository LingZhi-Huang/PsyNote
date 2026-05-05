package com.psynote.psynote.util;

import java.util.UUID;

/**
 * ID生成工具类
 */
public class IdGenerator {
    
    /**
     * 生成用户ID
     */
    public static String generateUserId() {
        return "u" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
    
    /**
     * 生成课程ID
     */
    public static String generateCourseId() {
        return "c" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
    
    /**
     * 生成知识库ID
     */
    public static String generateKbId() {
        return "kb" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
    
    /**
     * 生成文件ID
     */
    public static String generateFileId() {
        return "f" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
    
    /**
     * 生成问答ID
     */
    public static String generateQaId() {
        return "qa" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
    
    /**
     * 生成试题ID
     */
    public static String generateQuestionId() {
        return "q" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
    
    /**
     * 生成收藏ID
     */
    public static String generateCollectId() {
        return "col" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
}
