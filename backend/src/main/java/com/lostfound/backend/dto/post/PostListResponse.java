package com.lostfound.backend.dto.post;

import java.util.List;

public record PostListResponse(List<PostListItemResponse> items) {
}

