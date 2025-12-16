package com.lostfound.backend.dto.post;

import jakarta.validation.constraints.NotBlank;

public record PostStatusUpdateRequest(@NotBlank String status) {
}

