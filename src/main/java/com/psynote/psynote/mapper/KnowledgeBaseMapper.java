package com.psynote.psynote.mapper;

import com.psynote.psynote.entity.KnowledgeBase;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 知识库Mapper
 */
@Mapper
public interface KnowledgeBaseMapper {
    
    @Select("SELECT * FROM knowledge_base WHERE course_id = #{courseId}")
    List<KnowledgeBase> findByCourseId(String courseId);
    
    @Select("SELECT * FROM knowledge_base WHERE kb_id = #{kbId}")
    KnowledgeBase findByKbId(String kbId);
    
    @Insert("INSERT INTO knowledge_base(kb_id, kb_name, course_id, user_id, create_time, update_time) " +
            "VALUES(#{kbId}, #{kbName}, #{courseId}, #{userId}, NOW(), NOW())")
    int insert(KnowledgeBase knowledgeBase);
    
    @Delete("DELETE FROM knowledge_base WHERE kb_id = #{kbId}")
    int delete(String kbId);
}
