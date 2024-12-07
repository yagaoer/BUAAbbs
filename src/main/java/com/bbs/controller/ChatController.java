package com.bbs.controller;


import com.bbs.Result.CommonResult;
import com.bbs.Result.PageResult;
import com.bbs.dto.AuthorDto;
import com.bbs.dto.ChatDto;
import com.bbs.dto.UserDto;
import com.bbs.entity.Chat;
import com.bbs.entity.User;
import com.bbs.mapper.ChatMapper;
import com.bbs.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chats")
public class ChatController {

    @Autowired
    private ChatService chatService;

    /**
     * 获取所有联系人
     * @param userId
     * @return
     */
    @GetMapping("/findRelation/{userId}")
    public CommonResult findRelations(@PathVariable Integer userId) {
        List<User> relations = chatService.findRelations(userId);
        return CommonResult.success(relations);
    }

    /**
     * 发送消息
     * @param chatDto
     * @return
     */
    @PostMapping("/add")
    public CommonResult add(@RequestBody ChatDto chatDto) {
        chatService.add(chatDto);
        return CommonResult.success("发送成功");
    }

    /**
     * 获取两人的互动记录
     * @param userId1
     * @param userId2
     * @return
     */
    @GetMapping("/getChats/{userId1}/{userId2}/{pageNumber}/{pageSize}")
    public CommonResult getChats(@PathVariable Integer userId1, @PathVariable Integer userId2,
                                 @PathVariable int pageNumber, @PathVariable int pageSize) {
        PageResult result = chatService.geChats(userId1, userId2, pageNumber, pageSize);
        return CommonResult.success(result);
    }

    /**
     * 群发
     * @param chatDto
     * @return
     */
    @PostMapping("/addAll")
    public CommonResult addAll(@RequestBody ChatDto chatDto) {
        chatService.addAll(chatDto);
        return CommonResult.success("发送成功");
    }
}
