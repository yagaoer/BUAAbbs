package com.bbs.mapper;

import com.bbs.entity.Chat;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChatMapper {
    // 根据userId查找用户联系人
    List<Integer> findFriends(@Param("userId") Integer userId);

    // 消息表chats插入数据
    @Insert("INSERT INTO chats (from_id, to_id, message, created_at) " +
            "VALUES (#{fromId}, #{toId}, #{message}, #{createdAt})")
    void insert(Chat chat);

    // 根据userId1和userId2分页查询用户之间的聊天记录
    List<Chat> selectAll(@Param("userId1") Integer userId1, @Param("userId2") Integer userId2, @Param("pageNumber") int pageNumber, @Param("pageSize") int pageSize);

    // 根据userId1和userId2查询聊天记录总数
    Integer count(@Param("userId1") Integer userId1, @Param("userId2") Integer userId2);

    void insertAll(List<Chat> chats);
}
