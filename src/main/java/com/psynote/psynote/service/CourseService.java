package com.psynote.psynote.service;

import com.psynote.psynote.dto.request.CourseCreateRequest;
import com.psynote.psynote.entity.Course;

import java.util.List;
import java.util.Map;

/**
 * 课程服务接口
 */
public interface CourseService {
    
    /**
     * 创建课程
     */
    Map<String, Object> createCourse(String userId, CourseCreateRequest request);
    
    /**
     * 获取课程列表
     */
    List<Course> getCourseList(String userId);
    
    /**
     * 更新课程
     */
    void updateCourse(String courseId, CourseCreateRequest request);
    
    /**
     * 删除课程
     */
    void deleteCourse(String courseId);
}
