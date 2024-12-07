package com.bbs.service;


import com.bbs.Result.PageResult;
import com.bbs.dto.AuthorDto;
import com.bbs.dto.ChatDto;
import com.bbs.dto.UserDto;
import com.bbs.entity.Chat;
import com.bbs.entity.User;
import com.bbs.mapper.ChatMapper;
import com.bbs.mapper.UserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ChatService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ChatMapper chatMapper;

    public List<User> findRelations(Integer userId) {
        List<Integer> relationIds = chatMapper.findFriends(userId);
        List<User> relations = new ArrayList<>();
        for (int i = 0; i < relationIds.size(); i++) {
            User user = userMapper.findById(relationIds.get(i));
            user.setPassword("");
            relations.add(user);
        }
        return relations.subList(0, Math.min(10, relations.size()));
    }

    public void add(ChatDto chatDto) {
        Chat chat = new Chat();

        // message from to
        chat.setMessage(chatDto.getMessage());
        chat.setFromId(chatDto.getFromId());
        chat.setToId(chatDto.getToId());
        // createAt
        chat.setCreatedAt(LocalDateTime.now());

        chatMapper.insert(chat);
    }

    public PageResult geChats(Integer userId1, Integer userId2, int pageNumber, int pageSize) {
        List<Chat> chats = chatMapper.selectAll(userId1, userId2, pageNumber, pageSize);
        Collections.reverse(chats);
        return new PageResult(chatMapper.count(userId1, userId2), chats);
    }

    public void addAll(ChatDto chatDto) {
        List<User> users = userMapper.findAll();
//        List<Chat> chats = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            Chat chat = new Chat();
            chat.setFromId(chatDto.getFromId());
            chat.setToId(users.get(i).getId());
            chat.setMessage(chatDto.getMessage());
            chat.setCreatedAt(LocalDateTime.now());
            chatMapper.insert(chat);
        }
//        chatMapper.insertAll(chats);
    }
}
