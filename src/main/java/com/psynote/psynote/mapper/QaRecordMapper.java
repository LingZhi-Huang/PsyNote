package com.psynote.psynote.mapper;

import com.psynote.psynote.entity.QaRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 问答记录Mapper
 */
@Mapper
public interface QaRecordMapper {
    
    @Select("SELECT * FROM qa_record WHERE user_id = #{userId} AND course_id = #{courseId} ORDER BY create_time DESC")
    List<QaRecord> findByUserIdAndCourseId(@Param("userId") String userId, @Param("courseId") String courseId);
    
    @Select("SELECT * FROM qa_record WHERE qa_id = #{qaId}")
    QaRecord findByQaId(String qaId);
    
    @Insert("INSERT INTO qa_record(qa_id, user_id, course_id, kb_id, question, answer, is_found, source_list, create_time) " +
            "VALUES(#{qaId}, #{userId}, #{courseId}, #{kbId}, #{question}, #{answer}, #{isFound}, #{sourceList}, NOW())")
    int insert(QaRecord qaRecord);
}
