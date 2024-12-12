package com.bbs.service;

import com.bbs.Result.PageResult;
import com.bbs.dto.UserDto;
import com.bbs.dto.UserTagDto;
import com.bbs.entity.User;
import com.bbs.mapper.UserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    private String defaultAvatar = "http://47.93.187.154:8082/imgview/avatar.jpg";
    private String defaultProfile = "这个人很高冷，什么都没有留下。";

    public int register(User user) {
        // 后期加密、jwt令牌
        if (userMapper.findByUsername(user.getUsername()) != null) {// 用户名已存在
            return -1;
        }
        if (userMapper.findByEmail(user.getEmail()) != null) {// 邮箱已存在
            return -2;
        }
        user.setAvatar(defaultAvatar);
        user.setProfile(defaultProfile);
        user.setCreatedAt(LocalDateTime.now());
        userMapper.insert(user);
        return userMapper.findByUsername(user.getUsername()).getId();
    }

    public int login(User user) {
        User userGet = userMapper.findByUsername(user.getUsername());
        if (userGet != null) {//用户名存在
            if (userGet.getPassword().equals(user.getPassword())) {// 密码正确
                userGet.setLastLogin(LocalDateTime.now());
                userMapper.update(userGet);
                return userGet.getId();
            }
            return -2;// 密码错误
        }
        return -1;// 用户名未注册
    }

    public User findUserById(Integer userId) {
        User user = userMapper.findById(userId);
        user.setPassword("");
        return user;
    }

    public void deleteUserById(Integer userId) {
        userMapper.deleteById(userId);
    }

    public Integer update(User user) {
        User userGet1 = userMapper.findByUsername(user.getUsername());
        if (userGet1 != null && !userGet1.getId().equals(user.getId())) {
            return -1;// 用户名已存在
        }
        User userGet2 = userMapper.findByEmail(user.getEmail());
        if (userGet2 != null && !userGet2.getId().equals(user.getId())) {
            return -2;// 邮箱已存在
        }
        userMapper.update(user);
        return user.getId();
    }

    public void focusTag(UserTagDto userTagDto) {
        userMapper.insertUserTag(userTagDto);
    }

    public void cancelFocusTag(UserTagDto userTagDto) {
        userMapper.deleteUserTag(userTagDto);
    }

    public PageResult pageQuery(int pageNumber, int pageSize) {
        List<User> users = userMapper.pageQuery(pageNumber, pageSize);
        return new PageResult(userMapper.count(), users);
    }

//    public String uploadAvatar(MultipartFile img, Integer userId) {
//        String url = PostService.uploadFile(img);
//        userMapper.updateAvatar(url, userId);
//        return url;
//    }
}
