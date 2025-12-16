package com.lostfound.backend.service;

import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.util.List;

@Service
public class AiTagService {
    private final UploadService uploadService;
    private final BailianVisionService bailianVisionService;

    public AiTagService(UploadService uploadService, BailianVisionService bailianVisionService) {
        this.uploadService = uploadService;
        this.bailianVisionService = bailianVisionService;
    }

    public List<String> tryGenerateTagsByImageUrl(String imageUrl) {
        try {
            Path path = uploadService.resolveUploadedPath(imageUrl);
            return bailianVisionService.recognizeChineseTags(path);
        } catch (Exception e) {
            return List.of();
        }
    }
}

