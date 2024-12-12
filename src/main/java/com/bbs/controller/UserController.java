package com.bbs.controller;

import com.bbs.Result.CommonResult;
import com.bbs.Result.PageResult;
import com.bbs.dto.UserTagDto;
import com.bbs.entity.User;
import com.bbs.service.PostService;
import com.bbs.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private PostService postService;

    /**
     * 用户注册
     * @param user
     * @return
     */
    @PostMapping("/register")
    public CommonResult register(@RequestBody User user) {
        Integer userId = userService.register(user);
        if (userId == -1) {
            return CommonResult.failed("该用户名已注册");
        }
        if (userId == -2) {
            return CommonResult.failed("该邮箱已注册");
        }
        return CommonResult.success(userId, "注册成功");
    }

    /**
     * 用户登录
     * @param user
     * @return
     */
    @PostMapping("/login")
    public CommonResult login(@RequestBody User user) {
        Integer userId = userService.login(user);
        if (userId == -1) {
            return CommonResult.failed("用户名未注册");
        }
        if (userId == -2) {
            return CommonResult.failed("密码错误");
        }
        return CommonResult.success(userId, "登录成功");
    }

    /**
     * 根据id获取用户
     * @param userId
     * @return
     */
    @GetMapping("/get/{userId}")
    public CommonResult get(@PathVariable Integer userId) {
        User user = userService.findUserById(userId);
        if (user == null) {
            return CommonResult.failed("用户id不存在");
        }
        return CommonResult.success(user);
    }

    /**
     * 删除用户
     * @param userId
     * @return
     */
    @PostMapping("/delete/{userId}")
    public CommonResult delete(@PathVariable Integer userId) {
        User user = userService.findUserById(userId);
        if (user == null) {
            return CommonResult.failed("用户id不存在");
        }
        userService.deleteUserById(userId);
        return CommonResult.success(userId);
    }

    /**
     * 更新用户信息
     * @param user
     * @return
     */
    @PostMapping("/update")
    public CommonResult update(@RequestBody User user) {
        Integer userId = userService.update(user);
        if (userId == -1) {
            return CommonResult.failed("用户名已存在");
        }
        if (userId == -2) {
            return CommonResult.failed("邮箱已存在");
        }
        return CommonResult.success(userId, "编辑成功");
    }

//    /**
//     * 上传头像
//     * @param img
//     * @return
//     */
//    @PostMapping("/updateAvatar/{userId}")
//    public CommonResult updateAvatar(@RequestParam("avatar") MultipartFile img, @PathVariable Integer userId) {
//        String url = userService.uploadAvatar(img, userId);
//        return CommonResult.success(url, "头像上传成功");
//    }

    /**
     * 用户关注Tag
     * @param userTagDto
     * @return
     */
    @PostMapping("/focusTag")
    public CommonResult focusTag(@RequestBody UserTagDto userTagDto) {
        userService.focusTag(userTagDto);
        return CommonResult.success(userTagDto.getUserId(), "话题关注成功");
    }

    /**
     * 用户取消关注Tag
     * @param userTagDto
     * @return
     */
    @PostMapping("/cancelFocusTag")
    public CommonResult cancelFocusTag(@RequestBody UserTagDto userTagDto) {
        userService.cancelFocusTag(userTagDto);
        return CommonResult.success(userTagDto.getUserId(), "话题取关成功");
    }

    /**
     * 获取所有用户
     * @param pageNumber
     * @param pageSize
     * @return
     */
    @GetMapping("/getAll/{pageNumber}/{pageSize}")
    public CommonResult getAll(@PathVariable int pageNumber, @PathVariable int pageSize) {
        PageResult result = userService.pageQuery(pageNumber, pageSize);
        return CommonResult.success(result);
    }
}
