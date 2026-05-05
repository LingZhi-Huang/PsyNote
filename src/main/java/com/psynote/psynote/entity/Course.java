package com.psynote.psynote.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 课程实体
 */
@Data
public class Course {
    private String courseId;
    private String courseName;
    private String courseCode;
    private String teacher;
    private String description;
    private String userId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
