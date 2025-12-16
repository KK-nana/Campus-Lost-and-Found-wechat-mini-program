package com.lostfound.backend.dto.comment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 创建评论请求
 */
public record CommentCreateRequest(
        @NotBlank @Size(max = 500) String content
) {
}
