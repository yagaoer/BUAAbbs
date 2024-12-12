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
public class PostDetailDto {
    // post
    private Integer postId;
    private String postType;
    private String postTitle;
    private AuthorDto postAuthor;
    private LocalDateTime postPublishDate;
    private List<String> postTags;
    private Integer postCommentNum;
    private Integer postLikeNum;
    private Integer postBookmarkNum;
    private Boolean isLiked;
    private Boolean isBookmarked;
    private List<PostContentDto> postContents;
    // cmt
    List<CommentDto> comments;
}
