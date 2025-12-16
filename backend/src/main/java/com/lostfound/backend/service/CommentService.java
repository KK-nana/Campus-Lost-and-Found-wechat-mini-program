package com.lostfound.backend.service;

import com.lostfound.backend.dto.comment.CommentCreateRequest;
import com.lostfound.backend.entity.CommentEntity;
import com.lostfound.backend.entity.PostEntity;
import com.lostfound.backend.entity.UserEntity;
import com.lostfound.backend.exception.ApiErrorCodes;
import com.lostfound.backend.exception.ApiException;
import com.lostfound.backend.repository.CommentRepository;
import com.lostfound.backend.repository.PostRepository;
import com.lostfound.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 评论服务
 * 处理评论的创建、删除、查询等业务逻辑
 */
@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository, PostRepository postRepository, UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    /**
     * 创建评论
     */
    @Transactional
    public CommentEntity create(long userId, long postId, CommentCreateRequest req) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "用户不存在"));
        PostEntity post = postRepository.findById(postId)
                .orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "帖子不存在"));

        CommentEntity comment = new CommentEntity();
        comment.setUser(user);
        comment.setPost(post);
        comment.setContent(req.content());
        return commentRepository.save(comment);
    }

    /**
     * 删除评论
     * 权限：评论发布者可删除自己的评论，帖子作者可删除自己帖子下的任意评论
     */
    @Transactional
    public void delete(long userId, long commentId) {
        CommentEntity comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "评论不存在"));

        boolean isCommentOwner = comment.getUser().getId().equals(userId);
        boolean isPostOwner = comment.getPost().getUser().getId().equals(userId);

        if (!isCommentOwner && !isPostOwner) {
            throw new ApiException(ApiErrorCodes.FORBIDDEN, "无权限删除此评论");
        }

        commentRepository.delete(comment);
    }

    /**
     * 查询帖子的评论列表
     */
    public List<CommentEntity> listByPostId(long postId) {
        // 验证帖子存在
        postRepository.findById(postId)
                .orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "帖子不存在"));
        return commentRepository.findByPostIdOrderByCreatedAtAsc(postId);
    }

    /**
     * 统计帖子的评论数量
     */
    public long countByPostId(long postId) {
        return commentRepository.countByPostId(postId);
    }

    /**
     * 判断用户是否可以删除某条评论
     */
    public boolean canDelete(Long currentUserId, CommentEntity comment) {
        if (currentUserId == null) {
            return false;
        }
        boolean isCommentOwner = comment.getUser().getId().equals(currentUserId);
        boolean isPostOwner = comment.getPost().getUser().getId().equals(currentUserId);
        return isCommentOwner || isPostOwner;
    }
}
