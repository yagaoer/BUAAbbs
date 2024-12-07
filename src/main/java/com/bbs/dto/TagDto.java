package com.bbs.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TagDto {
    private String tag;
    private Integer tagPersonNum;
    private Boolean isFocus;
    private String url;

    public TagDto(String url) {
        this.url = url;
    }
}
