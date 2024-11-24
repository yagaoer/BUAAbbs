package com.bbs.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Chat {
    private Integer chatId;
    private Integer fromId;
    private Integer toId;
    private String message;
    private LocalDateTime createdAt;
}
