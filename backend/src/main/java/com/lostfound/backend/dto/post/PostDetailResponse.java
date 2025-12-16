package com.lostfound.backend.dto.post;

import java.util.List;

public record PostDetailResponse(
        long id,
        String content,
        List<String> imageUrls,
        List<String> aiTags,
        String status,
        String statusLabel,
        String createdAt,
        String ownerWechatId,
        String ownerNickname,
        boolean canUpdateStatus
) {
}

