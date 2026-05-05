package com.psynote.psynote.mapper;

import com.psynote.psynote.entity.Collect;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 收藏Mapper
 */
@Mapper
public interface CollectMapper {
    
    @Select("SELECT * FROM collect WHERE user_id = #{userId} AND type = #{type}")
    List<Collect> findByUserIdAndType(@Param("userId") String userId, @Param("type") String type);
    
    @Select("SELECT * FROM collect WHERE collect_id = #{collectId}")
    Collect findByCollectId(String collectId);
    
    @Insert("INSERT INTO collect(collect_id, user_id, type, target_id, create_time) " +
            "VALUES(#{collectId}, #{userId}, #{type}, #{targetId}, NOW())")
    int insert(Collect collect);
    
    @Delete("DELETE FROM collect WHERE collect_id = #{collectId}")
    int delete(String collectId);
}
