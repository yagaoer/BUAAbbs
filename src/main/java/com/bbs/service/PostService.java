package com.bbs.service;

import com.bbs.Result.PageResult;
import com.bbs.dto.*;
import com.bbs.entity.*;
import com.bbs.mapper.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class PostService {
    @Autowired
    private PostMapper postMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private LikeMapper likeMapper;

    @Autowired
    private BookmarkMapper bookmarkMapper;

    public Integer createPost(CreatePostDto createPostDto) {
        // 帖子
        Post post = new Post();
        post.setUserId(createPostDto.getUserId());
        post.setPostArea(createPostDto.getPostArea());
        post.setPostType(createPostDto.getPostType());
        post.setPostTitle(createPostDto.getPostTitle());
        post.setCreatedAt(LocalDateTime.now());
        postMapper.insertPost(post);

        // 帖子-标签
        List<String> postTags = createPostDto.getPostTags();
        for (int i = 0; i < postTags.size(); i++) {
            PostTag postTag = new PostTag();
            postTag.setPostId(post.getPostId());
            postTag.setTag(postTags.get(i));
            postMapper.insertPostTag(postTag);
        }

        // 帖子-内容
        List<PostContentDto> postContentDtos = createPostDto.getPostContents();
        for (int i = 0; i < postContentDtos.size(); i++) {
            PostContent postContent = new PostContent();
            BeanUtils.copyProperties(postContentDtos.get(i), postContent);
            postContent.setPostId(post.getPostId());
            postMapper.insertPostContent(postContent);
        }
        return post.getPostId();
    }

    public List<Post> getPostsByTopicId(Long topicId) {
        return postMapper.findByTopicId(topicId);
    }

    public List<Post> searchPosts(String keyword, int page, int size) {
        int offset = (page - 1) * size;
        return postMapper.searchPosts(keyword, offset, size);
    }

    public PageResult getPosts(String postType, int postArea, int pageNumber, int pageSize, String tag) {
        // 固定页大小
        List<PostDto> postDtos = new ArrayList<>();
        List<Post> posts = postMapper.pageQuery(postType, postArea, pageNumber, pageSize, tag);

        for (int i = 0; i < posts.size(); i++) {
            // postId postTitle postPublishDate;
            Post post = posts.get(i);
            PostDto postDto = new PostDto();
            postDto.setPostId(post.getPostId());
            postDto.setPostTitle(post.getPostTitle());
            postDto.setPostPublishDate(post.getCreatedAt());

            // postAuthorDto
            AuthorDto authorDto = new AuthorDto();
            User user = userMapper.findById(post.getUserId());
            authorDto.setAvatar(user.getAvatar());
            authorDto.setName(user.getUsername());
            postDto.setPostAuthor(authorDto);

            // postTags
            List<String> postTags = postMapper.searchPostTags(post.getPostId());
            postDto.setPostTags(postTags);

            // postSummary
            List<PostContentDto> postContentDtos = postMapper.searchPostContents(post.getPostId());
            if (postContentDtos.size() != 0) {
                String type = postContentDtos.get(0).getType();
                String data = postContentDtos.get(0).getData();
                if (type.equals("text")) {
                    String regx = "(<.+?>)|(</.+?>)";
                    String res = data;
                    Matcher matcher = Pattern.compile(regx).matcher(res);
                    while (matcher.find()) {
                        // 替换图片
                        res = matcher.replaceAll("").replace(" ", "");
                    }
                    if (res.length() > 20) {
                        postDto.setPostSummary(data.substring(0, 20) + "...");
                    } else {
                        postDto.setPostSummary(res + "...");
                    }
                } else {
                    postDto.setPostSummary("[图片]");
                }
            }

            // postCommentNum postLikeNum postBookmarkNum
            postDto.setPostCommentNum(commentMapper.countByPostId(postDto.getPostId()));
            postDto.setPostLikeNum(likeMapper.countByPostId(postDto.getPostId()));
            postDto.setPostBookmarkNum(bookmarkMapper.countByPostId(postDto.getPostId()));
            postDtos.add(postDto);
        }
        return new PageResult(postMapper.countByTypeTagArea(postType, tag, postArea), postDtos);
    }

    public PostDetailDto getPostDetailById(Integer postId) {
        Post post = postMapper.searchPostById(postId);

        // postId postTitle postPublishDate;
        PostDetailDto postDetailDto = new PostDetailDto();
        postDetailDto.setPostId(post.getPostId());
        postDetailDto.setPostTitle(post.getPostTitle());
        postDetailDto.setPostPublishDate(post.getCreatedAt());

        // postAuthorDto
        AuthorDto postAuthor = new AuthorDto();
        User postUser = userMapper.findById(post.getUserId());
        postAuthor.setAvatar(postUser.getAvatar());
        postAuthor.setName(postUser.getUsername());
        postDetailDto.setPostAuthor(postAuthor);

        // postTags
        List<String> postTags = postMapper.searchPostTags(post.getPostId());
        postDetailDto.setPostTags(postTags);

        // postCommentNum postLikeNum postBookmarkNum
        postDetailDto.setPostCommentNum(commentMapper.countByPostId(postId));
        postDetailDto.setPostLikeNum(likeMapper.countByPostId(postId));
        postDetailDto.setPostBookmarkNum(bookmarkMapper.countByPostId(postId));

        // postContents
        List<PostContentDto> postContentDtos = postMapper.searchPostContents(post.getPostId());
        postDetailDto.setPostContents(postContentDtos);

        // comments
        List<Comment> comments = commentMapper.searchComments(post.getPostId());
        List<CommentDto> commentDtos = new ArrayList<>();
        for (Comment comment : comments) {
            CommentDto commentDto = new CommentDto();
            // cmtId cmtContent cmtPublishDate
            commentDto.setCmtId(comment.getCommentId());
            commentDto.setCmtContent(commentDto.getCmtContent());
            commentDto.setCmtPublishDate(comment.getCreatedAt());
            // cmtAuthor
            AuthorDto cmtAuthor = new AuthorDto();
            User cmtUser = userMapper.findById(comment.getUserId());
            cmtAuthor.setAvatar(cmtUser.getAvatar());
            cmtAuthor.setName(cmtUser.getUsername());
            commentDto.setCmtAuthor(cmtAuthor);

            commentDtos.add(commentDto);
        }
        postDetailDto.setComments(commentDtos);
        return postDetailDto;
    }

    public PageResult getTags(int pageNumber, int pageSize) {
        List<TagDto> tagDtos = new ArrayList<>();
        List<String> tags = postMapper.searchAllTags(pageNumber, pageSize);

        for (int i = 0; i < tags.size(); i++) {
            TagDto tagDto = new TagDto();
            tagDto.setTag(tags.get(i));
            tagDto.setTagPersonNum(userMapper.countTagFocus(tags.get(i)));
            tagDtos.add(tagDto);
        }
        return new PageResult(postMapper.countTags(), tagDtos);
    }

    public CommentDto createComment(CreateCommentDto createCommentDto) {
        Comment comment = new Comment();
        // postId userId content createdAt
        comment.setPostId(createCommentDto.getPostId());
        comment.setUserId(createCommentDto.getCmtAuthorId());
        comment.setContent(createCommentDto.getContent());
        comment.setCreatedAt(LocalDateTime.now());
        postMapper.insertComment(comment);

        CommentDto commentDto = new CommentDto();
        // cmtId cmtContent cmtPublishDate
        commentDto.setCmtId(comment.getCommentId());
        commentDto.setCmtContent(comment.getContent());
        commentDto.setCmtPublishDate(comment.getCreatedAt());
        // cmtAuthor
        AuthorDto cmtAuthor = new AuthorDto();
        User cmtUser = userMapper.findById(comment.getUserId());
        cmtAuthor.setAvatar(cmtUser.getAvatar());
        cmtAuthor.setName(cmtUser.getUsername());
        commentDto.setCmtAuthor(cmtAuthor);

        return commentDto;
    }
}
