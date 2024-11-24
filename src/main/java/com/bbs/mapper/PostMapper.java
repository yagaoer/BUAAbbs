package com.bbs.mapper;

import com.bbs.dto.PostContentDto;
import com.bbs.entity.Comment;
import com.bbs.entity.Post;
import com.bbs.entity.PostContent;
import com.bbs.entity.PostTag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PostMapper {

    void insertPost(Post post);

    @Select("SELECT * FROM posts WHERE topic_id = #{topicId}")
    List<Post> findByTopicId(Long topicId);

    @Select("SELECT * FROM posts WHERE content LIKE CONCAT('%', #{searchKeyword}, '%') LIMIT #{offset}, #{limit}")
    List<Post> searchPosts(@Param("searchKeyword") String searchKeyword, @Param("offset") int offset, @Param("limit") int limit);

    void insertPostTag(PostTag postTag);

    void insertPostContent(PostContent postContent);

    List<Post> pageQuery(@Param("postType") String postType, @Param("postArea") int postArea,
                         @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize,
                         @Param("tag") String tag, @Param("userId") Integer userId);

    Integer countByTypeTagAreaUser(@Param("postType") String postType, @Param("tag") String tag,
                               @Param("postArea") Integer postArea, @Param("userId") Integer userId);

    @Select("SELECT count(*) FROM posts")
    Integer count();

    List<String> searchPostTags(@Param("postId") Integer postId);

    List<PostContentDto> searchPostContents(@Param("postId") Integer postId);

    @Select("SELECT * FROM posts WHERE post_id = #{postId}")
    Post searchPostById(Integer postId);

    List<String> searchAllTagsPage(@Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    @Select("SELECT count(DISTINCT tag) FROM posttags")
    Integer countTags();

    void insertComment(Comment comment);

    @Select("SELECT DISTINCT tag FROM posttags")
    List<String> searchAllTags();

    @Select("SELECT * FROM posts WHERE post_type = #{postType}")
    List<Post> searchAllPosts(String postType);
}
