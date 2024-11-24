package com.bbs.mapper;

import com.bbs.entity.Chat;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChatMapper {

    List<Integer> findFriends(@Param("userId") Integer userId);

    @Insert("INSERT INTO chats (from_id, to_id, message, created_at) " +
            "VALUES (#{fromId}, #{toId}, #{message}, #{createdAt})")
    void insert(Chat chat);

    List<Chat> selectAll(@Param("userId1") Integer userId1, @Param("userId2") Integer userId2);
}
