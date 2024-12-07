package com.bbs.mapper;

import com.bbs.dto.CommentDto;
import com.bbs.dto.LikeBookmarkDto;
import com.bbs.dto.UserTagDto;
import com.bbs.entity.Comment;
import com.bbs.entity.LikeBookmark;
import com.bbs.entity.Post;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LikeMapper {
    // 点赞表likes插入数据
    @Insert("INSERT INTO likes (post_id, user_id, create_time) VALUES (#{postId}, #{userId}, #{createTime})")
    void insertLike(LikeBookmark likeBookmark);

    // 根据userId获取用户点赞记录，按点赞时间倒序
    @Select("SELECT post_id FROM likes WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Integer> getPostsByUserId(Integer userId);

    // 根据postId查询帖子的点赞数量
    @Select("SELECT count(*) FROM likes WHERE post_id = #{postId}")
    Integer countByPostId(Integer postId);

    // 根据userId查询用户点赞过的帖子数量
    @Select("SELECT count(*) FROM likes WHERE user_id = #{userId}")
    Integer countByUserId(Integer userId);

    // 根据userId和postId删除点赞记录
    @Delete("DELETE FROM likes WHERE user_id = #{userId} AND post_id = #{postId}")
    void deleteLike(LikeBookmarkDto likeBookmarkDto);

    // 根据postId删除帖子所有点赞记录
    @Delete("DELETE FROM likes WHERE post_id = #{postId}")
    void deleteByPostId(Integer postId);

    // 根据userId和postId查询点赞信息
    @Select("SELECT * FROM likes WHERE user_id = #{userId} AND post_id = #{postId}")
    LikeBookmarkDto selectRecord(@Param("userId") Integer userId, @Param("postId") Integer postId);
}
