package com.lostfound.backend.dto.comment;

import java.util.List;

/**
 * 评论列表响应
 */
public record CommentListResponse(
        List<CommentResponse> items,
        long total
) {
}
