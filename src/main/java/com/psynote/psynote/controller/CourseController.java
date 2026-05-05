package com.psynote.psynote.controller;

import com.psynote.psynote.common.Result;
import com.psynote.psynote.dto.request.CourseCreateRequest;
import com.psynote.psynote.entity.Course;
import com.psynote.psynote.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 课程管理控制器
 */
@Tag(name = "课程管理模块")
@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    
    private final CourseService courseService;
    
    @Operation(summary = "创建课程")
    @PostMapping("/create")
    public Result<Map<String, Object>> createCourse(HttpServletRequest request, 
                                                     @RequestBody CourseCreateRequest courseRequest) {
        String userId = (String) request.getAttribute("userId");
        Map<String, Object> result = courseService.createCourse(userId, courseRequest);
        return Result.success("创建成功", result);
    }
    
    @Operation(summary = "获取课程列表")
    @GetMapping("/list")
    public Result<List<Course>> getCourseList(HttpServletRequest request) {
        String userId = (String) request.getAttribute("userId");
        List<Course> courses = courseService.getCourseList(userId);
        return Result.success(courses);
    }
    
    @Operation(summary = "修改课程")
    @PutMapping("/update/{courseId}")
    public Result<Void> updateCourse(@PathVariable String courseId,
                                     @RequestBody CourseCreateRequest courseRequest) {
        courseService.updateCourse(courseId, courseRequest);
        return Result.success();
    }
    
    @Operation(summary = "删除课程")
    @DeleteMapping("/delete/{courseId}")
    public Result<Void> deleteCourse(@PathVariable String courseId) {
        courseService.deleteCourse(courseId);
        return Result.success();
    }
}
