package com.bbs.mapper;

import com.bbs.dto.PostContentDto;
import com.bbs.entity.*;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PostMapper {
    // 帖子表posts插入数据
    void insertPost(Post post);

    @Select("SELECT * FROM posts WHERE topic_id = #{topicId}")
    List<Post> findByTopicId(Long topicId);

    @Select("SELECT * FROM posts WHERE content LIKE CONCAT('%', #{searchKeyword}, '%') LIMIT #{offset}, #{limit}")
    List<Post> searchPosts(@Param("searchKeyword") String searchKeyword, @Param("offset") int offset, @Param("limit") int limit);

    // 帖子-标签表posttags插入数据
    void insertPostTag(PostTag postTag);

    // 帖子-内容表postcontents插入数据
    void insertPostContent(PostContent postContent);

    // 分页查询所有帖子，以帖子种类、帖子分区、引用标签和发布者为筛选
    List<Post> pageQuery(@Param("postType") String postType, @Param("postArea") int postArea,
                         @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize,
                         @Param("tag") String tag, @Param("userId") Integer userId);

    // 查询帖子数量，以帖子种类、引用标签、帖子分区和发布者为筛选
    Integer countByTypeTagAreaUser(@Param("postType") String postType, @Param("tag") String tag,
                               @Param("postArea") Integer postArea, @Param("userId") Integer userId);

    @Select("SELECT count(*) FROM posts")
    Integer count();

    // 根据postId查询帖子-标签信息
    List<String> searchPostTags(@Param("postId") Integer postId);

    // 根据postId查询帖子-内容信息
    List<PostContentDto> searchPostContents(@Param("postId") Integer postId);

    // 根据postId查询帖子信息
    Post searchPostById(@Param("postId") Integer postId);

    // 分页查询所有tag
    List<String> searchAllTagsPage(@Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    // 查询tag总数量
    @Select("SELECT count(DISTINCT tag) FROM posttags")
    Integer countTags();

    // 评论表comments插入数据
    void insertComment(Comment comment);

    // 查询所有tag
    @Select("SELECT DISTINCT tag FROM posttags")
    List<String> searchAllTags();

    // 根据userId分页查询点赞记录
    List<Post> pageQueryLikeByUserId(@Param("userId") Integer userId, @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    // 根据userId分页查询收藏记录
    List<Post> pageQueryBookmarkByUserId(@Param("userId") Integer userId, @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    // 根据postId删除帖子
    @Delete("DELETE FROM posts WHERE post_id = #{postId}")
    void deletePost(Integer postId);

    // 根据postId删除帖子所有评论
    @Delete("DELETE FROM comments WHERE post_id = #{postId}")
    void deleteCommentByPostId(Integer postId);

    // 根据postId删除帖子-内容信息
    @Delete("DELETE FROM postcontents WHERE post_id = #{postId}")
    void deletePostContentByPostId(Integer postId);

    // 根据postId删除帖子-标签信息
    @Delete("DELETE FROM posttags WHERE post_id = #{postId}")
    void deletePostTagsByPostId(Integer postId);

    // 查询最热门的10条帖子，以点赞数量、收藏数量、评论数量以及三者之和为权重类别，以帖子种类为筛选
    List<Post> queryHot(@Param("postType") String postType, @Param("like") int like, @Param("bookmark") int bookmark,
                        @Param("comment") int comment, @Param("all") int all);

    @Delete("DELETE FROM comments WHERE comment_id = #{cmtId}")
    void deleteCommentByCmtId(Integer cmtId);

    void insertReport(Report report);

    List<Post> pageQueryPostReport(@Param("reportType") String reportType, @Param("reason") int reason, @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    Integer countReport(@Param("reportType") String reportType, @Param("reason") int reason);

    List<Comment> pageQueryCommentReport(@Param("reportType") String reportType, @Param("reason") int reason, @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    List<User> pageQueryUserReport(@Param("reportType") String reportType, @Param("reason") int reason, @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    @Select("SELECT * FROM reports WHERE report_id = #{reportId}")
    Report searchReportById(Integer reportId);
}
