package com.lostfound.backend.dto.comment;

/**
 * 评论响应
 */
public record CommentResponse(
        long id,
        String content,
        String createdAt,
        long userId,
        String userNickname,
        boolean canDelete
) {
}
