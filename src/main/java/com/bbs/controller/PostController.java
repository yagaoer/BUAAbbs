package com.bbs.controller;

import com.bbs.Result.CommonResult;
import com.bbs.Result.PageResult;
import com.bbs.dto.*;
import com.bbs.entity.Comment;
import com.bbs.entity.Post;
import com.bbs.service.CommentService;
import com.bbs.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    /**
     * 创建帖子/问题
     * @param createPostDto
     * @return
     */
    @PostMapping("/add")
    public CommonResult createPost(@RequestBody CreatePostDto createPostDto) {
        Integer postId = postService.createPost(createPostDto);
        return CommonResult.success(postId, "帖子创建成功");
    }

    /**
     * 分页查询Tag下的所有帖子/问题
     * @param tag
     * @param pageNumber
     * @return
     */
    @GetMapping("/getTag/{postType}/{tag}/{pageNumber}/{pageSize}")
    public CommonResult getByTag(@PathVariable String postType, @PathVariable String tag,
                                 @PathVariable int pageNumber, @PathVariable int pageSize) {
        PageResult result = postService.getPosts(postType, 0, pageNumber, pageSize, tag);
        return CommonResult.success(result);
    }

    /**
     * 分页查询所有帖子/问题
     * @param pageNumber
     * @return
     */
    @GetMapping("/get/{postType}/{postArea}/{pageNumber}/{pageSize}")
    public CommonResult getAll(@PathVariable String postType, @PathVariable int postArea,
                               @PathVariable int pageNumber, @PathVariable int pageSize) {
        PageResult result = postService.getPosts(postType, postArea, pageNumber, pageSize, null);
        return CommonResult.success(result);
    }

    /**
     * 根据ID获取帖子（问题）
     * @param postId
     * @return
     */
    @GetMapping("/getID/{postId}")
    public CommonResult getByID(@PathVariable Integer postId) {
        PostDetailDto postDetailDto = postService.getPostDetailById(postId);
        return CommonResult.success(postDetailDto);
    }

    /**
     * 获取所有Tag
     * @param pageNumber
     * @param pageSize
     * @return
     */
    @GetMapping("/getAllTags/{pageNumber}/{pageSize}")
    public CommonResult getAllTags(@PathVariable int pageNumber, @PathVariable int pageSize) {
        PageResult result = postService.getTags(pageNumber, pageSize);
        return CommonResult.success(result);
    }

    /**
     * 为帖子新增加评论
     * @param createCommentDto
     * @return
     */
    @PostMapping("/addCmt")
    public CommonResult createComment(@RequestBody CreateCommentDto createCommentDto) {
        CommentDto commentDto = postService.createComment(createCommentDto);
        return CommonResult.success(commentDto);
    }
}
