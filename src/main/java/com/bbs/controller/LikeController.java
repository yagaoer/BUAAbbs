package com.bbs.controller;

import com.bbs.Result.CommonResult;
import com.bbs.dto.*;
import com.bbs.service.CommentService;
import com.bbs.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/likes")
public class LikeController {
    @Autowired
    private LikeService likeService;

    @Autowired
    private CommentService commentService;

    /**
     * 点赞帖子
     * @return
     */
    @PostMapping("/add")
    public CommonResult createLike(@RequestBody LikeBookmarkDto likeBookmarkDto) {
        likeService.createLike(likeBookmarkDto);
        return CommonResult.success("点赞成功");
    }

    /**
     * 取消点赞
     * @param likeBookmarkDto
     * @return
     */
    @PostMapping("/cancel")
    public CommonResult cancelLike(@RequestBody LikeBookmarkDto likeBookmarkDto) {
        likeService.cancelLike(likeBookmarkDto);
        return CommonResult.success("取消点赞成功");
    }

    /**
     * 获取用户点赞的帖子
     * @param userId
     * @return
     */
    @GetMapping("/user/{userId}")
    public CommonResult pageGetByUser(@PathVariable Integer userId) {
        List<PostDto> postDtos = likeService.getPosts(userId);
        return CommonResult.success(postDtos);
    }
}
