package com.lostfound.backend.dto.post;

import java.util.List;

public record PostListItemResponse(
        long id,
        String content,
        List<String> aiTags,
        String status,
        String statusLabel,
        String createdAt
) {
}

