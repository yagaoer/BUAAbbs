package com.bbs.mapper;

import com.bbs.dto.UserTagDto;
import com.bbs.entity.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    @Insert("INSERT INTO users (username, email, password, created_at) VALUES (#{username}, #{email}, #{password}, #{createdAt})")
    void insert(User user);

    @Select("SELECT * FROM users WHERE id = #{userId}")
    User findById(Integer userId);

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);

    @Delete("DELETE FROM users WHERE id = #{userId}")
    void deleteById(Integer userId);

    @Select("SELECT * FROM users WHERE email = #{email}")
    User findByEmail(String email);

    void update(User user);

    @Insert("INSERT INTO usertags (user_id, tag) VALUES (#{userId}, #{tag})")
    void insertUserTag(UserTagDto userTagDto);

    @Select("SELECT count(*) FROM usertags WHERE tag = #{tag}")
    Integer countTagFocus(String tag);
}
