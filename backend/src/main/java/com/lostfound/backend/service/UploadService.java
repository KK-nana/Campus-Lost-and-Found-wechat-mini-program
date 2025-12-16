package com.lostfound.backend.service;

import com.lostfound.backend.config.AppProperties;
import com.lostfound.backend.exception.ApiErrorCodes;
import com.lostfound.backend.exception.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.UUID;

@Service
public class UploadService {
    private static final Set<String> ALLOWED_TYPES = Set.of("image/jpeg", "image/png", "image/webp");

    private final Path uploadDir;

    public UploadService(AppProperties appProperties) {
        this.uploadDir = Path.of(appProperties.getUpload().getDirectory()).toAbsolutePath().normalize();
    }

    public String saveImage(MultipartFile file) {
        if (file == null || file.isEmpty()) throw new ApiException(ApiErrorCodes.BAD_REQUEST, "文件为空");
        if (!ALLOWED_TYPES.contains(file.getContentType())) throw new ApiException(ApiErrorCodes.BAD_REQUEST, "不支持的图片类型");

        try {
            Files.createDirectories(uploadDir.resolve("images"));
            String ext = guessExt(file.getContentType());
            String name = UUID.randomUUID().toString().replace("-", "") + ext;
            Path target = uploadDir.resolve("images").resolve(name).normalize();
            if (!target.startsWith(uploadDir)) throw new ApiException(ApiErrorCodes.BAD_REQUEST, "非法路径");
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, target);
            }
            return "/uploads/images/" + name;
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiException(ApiErrorCodes.INTERNAL_ERROR, "上传失败");
        }
    }

    public Path resolveUploadedPath(String relativeUrl) {
        if (relativeUrl == null || !relativeUrl.startsWith("/uploads/")) {
            throw new ApiException(ApiErrorCodes.BAD_REQUEST, "图片地址不合法");
        }
        String relativePath = relativeUrl.replaceFirst("^/uploads/", "");
        Path target = uploadDir.resolve(relativePath).normalize();
        if (!target.startsWith(uploadDir)) throw new ApiException(ApiErrorCodes.BAD_REQUEST, "图片地址不合法");
        return target;
    }

    private static String guessExt(String contentType) {
        return switch (contentType) {
            case "image/png" -> ".png";
            case "image/webp" -> ".webp";
            default -> ".jpg";
        };
    }
}

