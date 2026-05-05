package com.psynote.psynote.mapper;

import com.psynote.psynote.entity.User;
import org.apache.ibatis.annotations.*;

/**
 * 用户Mapper
 */
@Mapper
public interface UserMapper {
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);
    
    @Select("SELECT * FROM user WHERE user_id = #{userId}")
    User findByUserId(String userId);
    
    @Insert("INSERT INTO user(user_id, username, password, email, phone, create_time, update_time) " +
            "VALUES(#{userId}, #{username}, #{password}, #{email}, #{phone}, NOW(), NOW())")
    int insert(User user);
    
    @Update("UPDATE user SET email=#{email}, phone=#{phone}, update_time=NOW() WHERE user_id=#{userId}")
    int update(User user);
}
