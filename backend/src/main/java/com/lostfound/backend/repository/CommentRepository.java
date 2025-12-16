package com.lostfound.backend.repository;

import com.lostfound.backend.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<CommentEntity, Long> {
    /**
     * 根据帖子ID查询评论列表，按创建时间升序排列
     */
    List<CommentEntity> findByPostIdOrderByCreatedAtAsc(long postId);

    /**
     * 统计帖子的评论数量
     */
    long countByPostId(long postId);
}
