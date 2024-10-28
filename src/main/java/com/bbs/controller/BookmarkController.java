package com.bbs.controller;

import com.bbs.Result.CommonResult;
import com.bbs.Result.PageResult;
import com.bbs.dto.CreatePostDto;
import com.bbs.dto.LikeBookmarkDto;
import com.bbs.dto.PostDetailDto;
import com.bbs.dto.PostDto;
import com.bbs.entity.Comment;
import com.bbs.entity.Post;
import com.bbs.service.BookmarkService;
import com.bbs.service.CommentService;
import com.bbs.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookmarks")
public class BookmarkController {
    @Autowired
    private BookmarkService bookmarkService;

    @Autowired
    private CommentService commentService;

    /**
     * 收藏帖子
     * @return
     */
    @PostMapping("/add")
    public CommonResult createBookmark(@RequestBody LikeBookmarkDto likeBookmarkDto) {
        bookmarkService.createBookmark(likeBookmarkDto);
        return CommonResult.success("收藏成功");
    }

    /**
     * 获取用户收藏的帖子
     * @param userId
     * @return
     */
    @GetMapping("/user/{userId}")
    public CommonResult pageGetByUser(@PathVariable Integer userId) {
        List<PostDto> postDtos = bookmarkService.getPosts(userId);
        return CommonResult.success(postDtos);
    }
}
