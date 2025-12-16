package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.upload.UploadImageResponse;
import com.lostfound.backend.service.UploadService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/uploads")
public class UploadController {
    private final UploadService uploadService;

    public UploadController(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    @PostMapping("/images")
    public ApiResponse<UploadImageResponse> uploadImage(@RequestParam("file") MultipartFile file) {
        String url = uploadService.saveImage(file);
        return ApiResponse.ok(new UploadImageResponse(url));
    }
}

