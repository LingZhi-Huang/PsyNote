package com.psynote.psynote.dto.request;

import lombok.Data;

/**
 * 课程创建请求
 */
@Data
public class CourseCreateRequest {
    private String courseName;
    private String courseCode;
    private String teacher;
    private String description;
}
