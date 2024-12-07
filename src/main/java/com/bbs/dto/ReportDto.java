package com.bbs.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReportDto {
    private Integer reportId;
    private String reportType;
    private Object reportTarget;
    private AuthorDto reporter;
    private Integer reason;
    private String message;
    private LocalDateTime createdAt;
}
