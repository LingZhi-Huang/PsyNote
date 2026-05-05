package com.psynote.psynote.mapper;

import com.psynote.psynote.entity.Course;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 课程Mapper
 */
@Mapper
public interface CourseMapper {
    
    @Select("SELECT * FROM course WHERE user_id = #{userId}")
    List<Course> findByUserId(String userId);
    
    @Select("SELECT * FROM course WHERE course_id = #{courseId}")
    Course findByCourseId(String courseId);
    
    @Insert("INSERT INTO course(course_id, course_name, course_code, teacher, description, user_id, create_time, update_time) " +
            "VALUES(#{courseId}, #{courseName}, #{courseCode}, #{teacher}, #{description}, #{userId}, NOW(), NOW())")
    int insert(Course course);
    
    @Update("UPDATE course SET course_name=#{courseName}, course_code=#{courseCode}, " +
            "teacher=#{teacher}, description=#{description}, update_time=NOW() WHERE course_id=#{courseId}")
    int update(Course course);
    
    @Delete("DELETE FROM course WHERE course_id = #{courseId}")
    int delete(String courseId);
}
