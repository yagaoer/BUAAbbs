package com.bbs.controller;

import com.bbs.Result.CommonResult;
import com.bbs.Result.PageResult;
import com.bbs.dto.CreatePostDto;
import com.bbs.dto.LikeBookmarkDto;
import com.bbs.dto.PostDetailDto;
import com.bbs.dto.PostDto;
import com.bbs.entity.Comment;
import com.bbs.entity.Post;
import com.bbs.service.CommentService;
import com.bbs.service.LikeService;
import com.bbs.service.PostService;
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
