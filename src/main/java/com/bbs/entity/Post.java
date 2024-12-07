package com.bbs.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Post {
    private Integer postId;
    private Integer userId;
    private Integer postArea;
    private String postType;
    private String postTitle;
    private LocalDateTime createdAt;
    private Integer postCommentNum;
    private Integer postLikeNum;
    private Integer postBookmarkNum;
}
