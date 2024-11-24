package com.bbs.mapper;

import com.bbs.dto.UserDto;
import com.bbs.dto.UserTagDto;
import com.bbs.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Insert("INSERT INTO users (username, email, password, created_at) VALUES (#{username}, #{email}, #{password}, #{createdAt})")
    void insert(User user);

    @Select("SELECT * FROM users WHERE id = #{userId}")
    User findById(@Param("userId") Integer userId);

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(@Param("username") String username);

    @Delete("DELETE FROM users WHERE id = #{userId}")
    void deleteById(@Param("userId") Integer userId);

    @Select("SELECT * FROM users WHERE email = #{email}")
    User findByEmail(@Param("email") String email);

    void update(User user);

    @Insert("INSERT INTO usertags (user_id, tag) VALUES (#{userId}, #{tag})")
    void insertUserTag(UserTagDto userTagDto);

    @Select("SELECT count(*) FROM usertags WHERE tag = #{tag}")
    Integer countTagFocus(@Param("tag") String tag);

    @Select("SELECT * FROM usertags WHERE user_id = #{userId} AND tag = #{tag}")
    UserTagDto selectRecord(@Param("userId") Integer userId, @Param("tag") String tag);

    @Delete("DELETE FROM usertags WHERE user_id = #{userId} AND tag = #{tag}")
    void deleteUserTag(UserTagDto userTagDto);

    @Select("SELECT * FROM users ORDER BY created_at DESC")
    List<User> findAll();

    @Update("UPDATE users SET avatar = #{url} WHERE id = #{userId}")
    void updateAvatar(@Param("url") String url, @Param("userId") Integer userId);
}
