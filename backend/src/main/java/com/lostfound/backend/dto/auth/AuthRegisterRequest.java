package com.lostfound.backend.dto.auth;

import jakarta.validation.constraints.NotBlank;

public record AuthRegisterRequest(
        @NotBlank String wechatId,
        @NotBlank String nickname
) {
}

