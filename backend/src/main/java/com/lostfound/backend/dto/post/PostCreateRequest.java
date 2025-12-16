package com.lostfound.backend.dto.post;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PostCreateRequest(
        @NotBlank @Size(max = 300) String content,
        @NotNull @Size(max = 3) List<@NotBlank String> imageUrls
) {
}

