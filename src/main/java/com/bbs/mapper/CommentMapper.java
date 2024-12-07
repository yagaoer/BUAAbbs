package com.bbs.mapper;

import com.bbs.dto.CommentDto;
import com.bbs.entity.Comment;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CommentMapper {
    @Select("SELECT count(*) FROM comments")
    Integer count();

    @Insert("INSERT INTO comments (post_id, user_id, content, created_at) VALUES (#{postId}, #{userId}, #{content}, #{createdAt})")
    void insert(Comment comment);

    @Select("SELECT * FROM comments WHERE post_id = #{postId}")
    List<Comment> findByPostId(Integer postId);

    @Select("SELECT * FROM comments WHERE post_id = #{postId} ORDER BY created_at DESC")
    List<Comment> searchComments(Integer postId);

    @Select("SELECT count(*) FROM comments WHERE post_id = #{postId}")
    Integer countByPostId(Integer postId);

    @Select("SELECT * FROM comments WHERE comment_id = #{targetId}")
    Comment searchCommentById(Integer targetId);
}
