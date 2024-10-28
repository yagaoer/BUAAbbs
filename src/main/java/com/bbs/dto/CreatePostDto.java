package com.bbs.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreatePostDto {
    private Integer userId;
    //private String content;
    private String postTitle;
    private Integer postArea;
    private String postType;
    private List<String> postTags;
    private List<PostContentDto> postContents;
}
