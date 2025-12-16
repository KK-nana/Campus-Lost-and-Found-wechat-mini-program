package com.lostfound.backend.service;

import com.lostfound.backend.constant.CreditConstants;
import com.lostfound.backend.dto.post.PostCreateRequest;
import com.lostfound.backend.entity.PostEntity;
import com.lostfound.backend.entity.UserEntity;
import com.lostfound.backend.entity.enums.PostStatus;
import com.lostfound.backend.exception.ApiErrorCodes;
import com.lostfound.backend.exception.ApiException;
import com.lostfound.backend.repository.PostRepository;
import com.lostfound.backend.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public PostEntity create(long userId, PostCreateRequest req) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "用户不存在"));

        PostEntity post = new PostEntity();
        post.setUser(user);
        post.setContent(req.content());
        post.setImageUrls(req.imageUrls());
        post.setAiTags(List.of());
        post.setStatus(PostStatus.SEARCHING);
        return postRepository.save(post);
    }

    public PostEntity getById(long id) {
        return postRepository.findById(id).orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "帖子不存在"));
    }

    public List<PostEntity> list(String keyword, String status, int page, int size) {
        PostStatus parsed = parseStatusOrNull(status);
        return postRepository.findByFilter(keyword, parsed, PageRequest.of(Math.max(page, 0), Math.min(Math.max(size, 1), 50)));
    }

    @Transactional
    public void delete(long userId, long postId) {
        PostEntity post = getById(postId);
        if (!post.getUser().getId().equals(userId)) throw new ApiException(ApiErrorCodes.FORBIDDEN, "无权限删除");
        postRepository.delete(post);
    }

    @Transactional
    public PostEntity updateStatus(long userId, long postId, String nextStatus) {
        PostEntity post = getById(postId);
        if (!post.getUser().getId().equals(userId)) throw new ApiException(ApiErrorCodes.FORBIDDEN, "无权限更新");

        PostStatus current = post.getStatus();
        PostStatus next = parseStatusRequired(nextStatus);
        if (!current.canTransitionTo(next)) throw new ApiException(ApiErrorCodes.BAD_REQUEST, "状态流转不合法");

        if (next == PostStatus.RETURNED && !post.isCreditGranted()) {
            UserEntity user = post.getUser();
            user.setCreditScore(user.getCreditScore() + CreditConstants.RETURNED_BONUS_SCORE);
            post.setCreditGranted(true);
            userRepository.save(user);
        }

        post.setStatus(next);
        return postRepository.save(post);
    }

    @Transactional
    public PostEntity updateAiTags(long userId, long postId, List<String> tags) {
        PostEntity post = getById(postId);
        if (!post.getUser().getId().equals(userId)) throw new ApiException(ApiErrorCodes.FORBIDDEN, "无权限更新");
        post.setAiTags(tags == null ? List.of() : tags);
        return postRepository.save(post);
    }

    public static PostStatus parseStatusRequired(String status) {
        PostStatus parsed = parseStatusOrNull(status);
        if (parsed == null) throw new ApiException(ApiErrorCodes.BAD_REQUEST, "状态不合法");
        return parsed;
    }

    private static PostStatus parseStatusOrNull(String status) {
        if (status == null || status.isBlank()) return null;
        try {
            return PostStatus.valueOf(status.trim().toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }
}
