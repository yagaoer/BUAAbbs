package com.bbs.controller;

import com.bbs.Result.CommonResult;
import com.bbs.Result.PageResult;
import com.bbs.dto.LikeBookmarkDto;
import com.bbs.dto.PostDto;
import com.bbs.service.BookmarkService;
import com.bbs.service.CommentService;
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
     * 取消收藏
     * @param likeBookmarkDto
     * @return
     */
    @PostMapping("/cancel")
    public CommonResult cancelLike(@RequestBody LikeBookmarkDto likeBookmarkDto) {
        bookmarkService.cancelBookmark(likeBookmarkDto);
        return CommonResult.success("取消收藏成功");
    }

    /**
     * 获取用户收藏的帖子分页
     * @param userId
     * @param pageNumber
     * @param pageSize
     * @return
     */
    @GetMapping("/user/{userId}/{pageNumber}/{pageSize}")
    public CommonResult pageGetByUser(@PathVariable Integer userId, @PathVariable int pageNumber, @PathVariable int pageSize) {
        PageResult result = bookmarkService.getPosts(userId, pageNumber, pageSize);
        return CommonResult.success(result);
    }
}
