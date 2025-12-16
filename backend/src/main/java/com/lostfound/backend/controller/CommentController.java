package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.comment.CommentCreateRequest;
import com.lostfound.backend.dto.comment.CommentListResponse;
import com.lostfound.backend.dto.comment.CommentResponse;
import com.lostfound.backend.entity.CommentEntity;
import com.lostfound.backend.service.AuthService;
import com.lostfound.backend.service.CommentService;
import com.lostfound.backend.util.TimeUtil;
import com.lostfound.backend.web.AuthContext;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评论控制器
 * 处理评论的增删查接口
 */
@RestController
@RequestMapping("/api/posts/{postId}/comments")
public class CommentController {
    private final AuthService authService;
    private final CommentService commentService;

    public CommentController(AuthService authService, CommentService commentService) {
        this.authService = authService;
        this.commentService = commentService;
    }

    /**
     * 获取帖子的评论列表
     */
    @GetMapping
    public ApiResponse<CommentListResponse> list(@PathVariable("postId") long postId) {
        Long currentUserId = AuthContext.getCurrentUserId();
        List<CommentEntity> comments = commentService.listByPostId(postId);
        List<CommentResponse> items = comments.stream()
                .map(c -> toResponse(c, currentUserId))
                .toList();
        return ApiResponse.ok(new CommentListResponse(items, comments.size()));
    }

    /**
     * 发表评论
     */
    @PostMapping
    public ApiResponse<CommentResponse> create(
            @PathVariable("postId") long postId,
            @Valid @RequestBody CommentCreateRequest req
    ) {
        long userId = authService.requireCurrentUserId();
        CommentEntity created = commentService.create(userId, postId, req);
        return ApiResponse.ok(toResponse(created, userId));
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/{commentId}")
    public ApiResponse<Void> delete(
            @PathVariable("postId") long postId,
            @PathVariable("commentId") long commentId
    ) {
        long userId = authService.requireCurrentUserId();
        commentService.delete(userId, commentId);
        return ApiResponse.ok(null);
    }

    private CommentResponse toResponse(CommentEntity comment, Long currentUserId) {
        return new CommentResponse(
                comment.getId(),
                comment.getContent(),
                TimeUtil.format(comment.getCreatedAt()),
                comment.getUser().getId(),
                comment.getUser().getNickname(),
                commentService.canDelete(currentUserId, comment)
        );
    }
}
