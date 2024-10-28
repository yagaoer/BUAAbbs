package com.bbs.controller;

import com.bbs.Result.CommonResult;
import com.bbs.dto.UserTagDto;
import com.bbs.entity.User;
import com.bbs.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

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

    /**
     * 用户关注标签
     * @param userTagDto
     * @return
     */
    @PostMapping("/focusTag")
    public CommonResult focusTag(@RequestBody UserTagDto userTagDto) {
        userService.focusTag(userTagDto);
        return CommonResult.success(userTagDto.getUserId());
    }
}
