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
public class Report {
    private Integer reportId;
    private String reportType;
    private Integer targetId;
    private Integer userId;
    private Integer reason;
    private String message;
    private LocalDateTime createdAt;
}
