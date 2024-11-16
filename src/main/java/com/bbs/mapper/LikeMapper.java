package com.bbs.mapper;

import com.bbs.dto.CommentDto;
import com.bbs.dto.LikeBookmarkDto;
import com.bbs.entity.Comment;
import com.bbs.entity.Post;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LikeMapper {
    @Insert("INSERT INTO likes (post_id, user_id) VALUES (#{postId}, #{userId})")
    void insertLike(LikeBookmarkDto likeBookmarkDto);

    @Select("SELECT * FROM likes WHERE user_id = #{userId}")
    List<Post> getPostsByUserId(Integer userId);

    @Select("SELECT count(*) FROM likes WHERE post_id = #{postId}")
    Integer countByPostId(Integer postId);

    @Delete("DELETE FROM likes WHERE user_id = #{userId} AND post_id = #{postId}")
    void deleteLike(LikeBookmarkDto likeBookmarkDto);
}
