package com.psynote.psynote.mapper;

import com.psynote.psynote.entity.ExamQuestion;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 试题Mapper
 */
@Mapper
public interface ExamQuestionMapper {
    
    @Select("SELECT * FROM exam_question WHERE question_id = #{questionId}")
    ExamQuestion findByQuestionId(String questionId);
    
    @Select("SELECT * FROM exam_question WHERE course_id = #{courseId} AND kb_id = #{kbId}")
    List<ExamQuestion> findByCourseIdAndKbId(@Param("courseId") String courseId, @Param("kbId") String kbId);
    
    @Insert("INSERT INTO exam_question(question_id, course_id, kb_id, type, question, options, answer, analysis, create_time) " +
            "VALUES(#{questionId}, #{courseId}, #{kbId}, #{type}, #{question}, #{options}, #{answer}, #{analysis}, NOW())")
    int insert(ExamQuestion examQuestion);
}
