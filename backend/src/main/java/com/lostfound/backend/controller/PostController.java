package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.post.*;
import com.lostfound.backend.entity.PostEntity;
import com.lostfound.backend.service.AuthService;
import com.lostfound.backend.service.AiTagService;
import com.lostfound.backend.service.PostService;
import com.lostfound.backend.util.TimeUtil;
import com.lostfound.backend.web.AuthContext;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final AuthService authService;
    private final PostService postService;
    private final AiTagService aiTagService;

    public PostController(AuthService authService, PostService postService, AiTagService aiTagService) {
        this.authService = authService;
        this.postService = postService;
        this.aiTagService = aiTagService;
    }

    @GetMapping
    public ApiResponse<PostListResponse> list(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false, defaultValue = "20") int size
    ) {
        List<PostListItemResponse> items = postService.list(keyword, status, page, size).stream()
                .map(this::toListItem)
                .toList();
        return ApiResponse.ok(new PostListResponse(items));
    }

    @GetMapping("/{id}")
    public ApiResponse<PostDetailResponse> detail(@PathVariable("id") long id) {
        PostEntity post = postService.getById(id);
        Long currentUserId = AuthContext.getCurrentUserId();
        boolean canUpdate = currentUserId != null && post.getUser().getId().equals(currentUserId);
        return ApiResponse.ok(toDetail(post, canUpdate));
    }

    @PostMapping
    public ApiResponse<PostDetailResponse> create(@Valid @RequestBody PostCreateRequest req) {
        long userId = authService.requireCurrentUserId();
        PostEntity created = postService.create(userId, req);
        if (req.imageUrls() != null && !req.imageUrls().isEmpty()) {
            List<String> tags = aiTagService.tryGenerateTagsByImageUrl(req.imageUrls().getFirst());
            if (!tags.isEmpty()) {
                created = postService.updateAiTags(userId, created.getId(), tags);
            }
        }
        return ApiResponse.ok(toDetail(created, true));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable("id") long id) {
        long userId = authService.requireCurrentUserId();
        postService.delete(userId, id);
        return ApiResponse.ok(null);
    }

    @PatchMapping("/{id}/status")
    public ApiResponse<PostDetailResponse> updateStatus(@PathVariable("id") long id, @Valid @RequestBody PostStatusUpdateRequest req) {
        long userId = authService.requireCurrentUserId();
        PostEntity updated = postService.updateStatus(userId, id, req.status());
        return ApiResponse.ok(toDetail(updated, true));
    }

    private PostListItemResponse toListItem(PostEntity post) {
        return new PostListItemResponse(
                post.getId(),
                post.getContent(),
                post.getAiTags(),
                post.getStatus().name(),
                post.getStatus().getLabel(),
                TimeUtil.format(post.getCreatedAt())
        );
    }

    private PostDetailResponse toDetail(PostEntity post, boolean canUpdateStatus) {
        return new PostDetailResponse(
                post.getId(),
                post.getContent(),
                post.getImageUrls(),
                post.getAiTags(),
                post.getStatus().name(),
                post.getStatus().getLabel(),
                TimeUtil.format(post.getCreatedAt()),
                post.getUser().getWechatId(),
                post.getUser().getNickname(),
                canUpdateStatus
        );
    }
}
