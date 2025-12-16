package com.lostfound.backend.repository;

import com.lostfound.backend.entity.PostEntity;
import com.lostfound.backend.entity.enums.PostStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PostRepository extends JpaRepository<PostEntity, Long> {
    Optional<PostEntity> findById(long id);

    @Query("""
            select p from PostEntity p
            where (:status is null or p.status = :status)
              and (:keyword is null or :keyword = '' or p.content like concat('%', :keyword, '%') or p.aiTagsText like concat('%', :keyword, '%'))
            order by p.createdAt desc
            """)
    List<PostEntity> findByFilter(@Param("keyword") String keyword, @Param("status") PostStatus status, Pageable pageable);
}

