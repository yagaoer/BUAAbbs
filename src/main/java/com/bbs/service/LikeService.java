package com.bbs.service;

import com.bbs.Result.PageResult;
import com.bbs.dto.AuthorDto;
import com.bbs.dto.LikeBookmarkDto;
import com.bbs.dto.PostContentDto;
import com.bbs.dto.PostDto;
import com.bbs.entity.LikeBookmark;
import com.bbs.entity.Post;
import com.bbs.entity.User;
import com.bbs.mapper.*;
import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.bbs.service.PostService.removeHtmlTags;

@Service
public class LikeService {
    @Autowired
    private PostMapper postMapper;

    @Autowired
    private LikeMapper likeMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private BookmarkMapper bookmarkMapper;
    @Autowired
    private PostService postService;

    public void createLike(LikeBookmarkDto likeBookmarkDto) {
        LikeBookmark likeBookmark = new LikeBookmark();
        likeBookmark.setUserId(likeBookmarkDto.getUserId());
        likeBookmark.setPostId(likeBookmarkDto.getPostId());
        likeBookmark.setCreateTime(LocalDateTime.now());
        likeMapper.insertLike(likeBookmark);
    }

    public PageResult getPosts(Integer userId, int pageNumber, int pageSize) {
        List<Post> posts = postMapper.pageQueryLikeByUserId(userId, pageNumber, pageSize);
        List<PostDto> postDtos = postService.getPostDtos(posts);
        return new PageResult(likeMapper.countByUserId(userId), postDtos);
    }

    public void cancelLike(LikeBookmarkDto likeBookmarkDto) {
        likeMapper.deleteLike(likeBookmarkDto);
    }
}
