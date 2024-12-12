package com.bbs.mapper;

import com.bbs.dto.UserDto;
import com.bbs.dto.UserTagDto;
import com.bbs.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    // 用户表users插入数据
    @Insert("INSERT INTO users (username, email, password, avatar, profile, created_at) " +
            "VALUES (#{username}, #{email}, #{password}, #{avatar}, #{profile}, #{createdAt})")
    void insert(User user);

    // 根据userId查询用户
    @Select("SELECT * FROM users WHERE id = #{userId}")
    User findById(@Param("userId") Integer userId);

    // 根据username查询用户
    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(@Param("username") String username);

    // 根据userId删除用户
    @Delete("DELETE FROM users WHERE id = #{userId}")
    void deleteById(@Param("userId") Integer userId);

    // 根据email查询用户
    @Select("SELECT * FROM users WHERE email = #{email}")
    User findByEmail(@Param("email") String email);

    // 更新用户信息
    void update(User user);

    // 用户-标签表usertags插入数据
    @Insert("INSERT INTO usertags (user_id, tag) VALUES (#{userId}, #{tag})")
    void insertUserTag(UserTagDto userTagDto);

    // 查询关注tag的用户数量
    @Select("SELECT count(*) FROM usertags WHERE tag = #{tag}")
    Integer countTagFocus(@Param("tag") String tag);

    // 根据userId和tag查询相应的关注信息
    @Select("SELECT * FROM usertags WHERE user_id = #{userId} AND tag = #{tag}")
    UserTagDto selectRecord(@Param("userId") Integer userId, @Param("tag") String tag);

    // 根据userId和tag删除相应的关注信息
    @Delete("DELETE FROM usertags WHERE user_id = #{userId} AND tag = #{tag}")
    void deleteUserTag(UserTagDto userTagDto);

    // 查询所有用户，按注册时间倒序返回
    @Select("SELECT * FROM users ORDER BY created_at DESC")
    List<User> findAll();

    @Update("UPDATE users SET avatar = #{url} WHERE id = #{userId}")
    void updateAvatar(@Param("url") String url, @Param("userId") Integer userId);

    List<User> pageQuery(@Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    @Select("SELECT count(id) FROM users")
    Integer count();
}
