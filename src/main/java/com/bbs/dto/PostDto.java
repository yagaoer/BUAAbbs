package com.bbs.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostDto {
    private Integer postId;
    private String postType;
    private String postTitle;
    private AuthorDto postAuthor;
    private LocalDateTime postPublishDate;
    private List<String> postTags;
    private String postSummary;
    private Integer postCommentNum;
    private Integer postLikeNum;
    private Integer postBookmarkNum;
}
