package com.lostfound.backend.dto.user;

public record MeResponse(
        String wechatId,
        String nickname,
        int creditScore,
        String title
) {
}

