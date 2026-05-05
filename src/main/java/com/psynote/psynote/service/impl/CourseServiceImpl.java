package com.psynote.psynote.service.impl;

import com.psynote.psynote.common.ResultCode;
import com.psynote.psynote.dto.request.CourseCreateRequest;
import com.psynote.psynote.entity.Course;
import com.psynote.psynote.exception.BusinessException;
import com.psynote.psynote.mapper.CourseMapper;
import com.psynote.psynote.service.CourseService;
import com.psynote.psynote.util.IdGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 课程服务实现
 */
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    
    private final CourseMapper courseMapper;
    
    @Override
    public Map<String, Object> createCourse(String userId, CourseCreateRequest request) {
        Course course = new Course();
        course.setCourseId(IdGenerator.generateCourseId());
        course.setCourseName(request.getCourseName());
        course.setCourseCode(request.getCourseCode());
        course.setTeacher(request.getTeacher());
        course.setDescription(request.getDescription());
        course.setUserId(userId);
        
        courseMapper.insert(course);
        
        Map<String, Object> result = new HashMap<>();
        result.put("courseId", course.getCourseId());
        result.put("createTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return result;
    }
    
    @Override
    public List<Course> getCourseList(String userId) {
        return courseMapper.findByUserId(userId);
    }
    
    @Override
    public void updateCourse(String courseId, CourseCreateRequest request) {
        Course course = courseMapper.findByCourseId(courseId);
        if (course == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "课程不存在");
        }
        
        course.setCourseName(request.getCourseName());
        course.setCourseCode(request.getCourseCode());
        course.setTeacher(request.getTeacher());
        course.setDescription(request.getDescription());
        
        courseMapper.update(course);
    }
    
    @Override
    public void deleteCourse(String courseId) {
        Course course = courseMapper.findByCourseId(courseId);
        if (course == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "课程不存在");
        }
        
        courseMapper.delete(courseId);
    }
}
