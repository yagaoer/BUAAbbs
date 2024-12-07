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
public interface BookmarkMapper {
    // 收藏表bookmarks插入数据
    @Insert("INSERT INTO bookmarks (post_id, user_id, create_time) VALUES (#{postId}, #{userId}, #{createTime})")
    void insertBookmark(LikeBookmark likeBookmark);

    // 根据userId获取用户收藏记录，按收藏时间倒序
    @Select("SELECT post_id FROM bookmarks WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Integer> getPostsByUserId(Integer userId);

    // 根据postId查询帖子的收藏数量
    @Select("SELECT count(*) FROM bookmarks WHERE post_id = #{postId}")
    Integer countByPostId(Integer postId);

    // 根据userId查询用户收藏过的帖子数量
    @Select("SELECT count(*) FROM bookmarks WHERE user_id = #{userId}")
    Integer countByUserId(Integer userId);

    // 根据userId和postId删除收藏记录
    @Delete("DELETE FROM bookmarks WHERE user_id = #{userId} AND post_id = #{postId}")
    void deleteBookmark(LikeBookmarkDto likeBookmarkDto);

    // 根据postId删除帖子所有收藏记录
    @Delete("DELETE FROM bookmarks WHERE post_id = #{postId}")
    void deleteByPostId(Integer postId);

    // 根据userId和postId查询收藏信息
    @Select("SELECT * FROM bookmarks WHERE user_id = #{userId} AND post_id = #{postId}")
    LikeBookmarkDto selectRecord(@Param("userId") Integer userId, @Param("postId") Integer postId);
}
