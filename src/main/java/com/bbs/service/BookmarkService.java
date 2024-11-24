package com.bbs.service;

import com.bbs.dto.AuthorDto;
import com.bbs.dto.LikeBookmarkDto;
import com.bbs.dto.PostContentDto;
import com.bbs.dto.PostDto;
import com.bbs.entity.LikeBookmark;
import com.bbs.entity.Post;
import com.bbs.entity.User;
import com.bbs.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class BookmarkService {
    @Autowired
    private BookmarkMapper bookmarkMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PostMapper postMapper;
    @Autowired
    private CommentMapper commentMapper;
    @Autowired
    private LikeMapper likeMapper;

    public void createBookmark(LikeBookmarkDto likeBookmarkDto) {
        LikeBookmark likeBookmark = new LikeBookmark();
        likeBookmark.setUserId(likeBookmarkDto.getUserId());
        likeBookmark.setPostId(likeBookmarkDto.getPostId());
        likeBookmark.setCreateTime(LocalDateTime.now());
        bookmarkMapper.insertBookmark(likeBookmark);
    }

    public List<PostDto> getPosts(Integer userId) {
        List<Integer> postIds = bookmarkMapper.getPostsByUserId(userId);
        List<PostDto> postDtos = new ArrayList<>();

        for (int i = 0; i < postIds.size(); i++) {
            // postId postTitle postPublishDate;
            Post post = postMapper.searchPostById(postIds.get(i));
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
        return postDtos;
    }

    public void cancelBookmark(LikeBookmarkDto likeBookmarkDto) {
        bookmarkMapper.deleteBookmark(likeBookmarkDto);
    }
}
