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
    @Insert("INSERT INTO bookmarks (post_id, user_id, create_time) VALUES (#{postId}, #{userId}, #{createTime})")
    void insertBookmark(LikeBookmark likeBookmark);

    @Select("SELECT post_id FROM bookmarks WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Integer> getPostsByUserId(Integer userId);

    @Select("SELECT count(*) FROM bookmarks WHERE post_id = #{postId}")
    Integer countByPostId(Integer postId);

    @Delete("DELETE FROM bookmarks WHERE user_id = #{userId} AND post_id = #{postId}")
    void deleteBookmark(LikeBookmarkDto likeBookmarkDto);

    @Select("SELECT * FROM bookmarks WHERE user_id = #{userId} AND post_id = #{postId}")
    LikeBookmarkDto selectRecord(@Param("userId") Integer userId, @Param("postId") Integer postId);
}
