package com.lostfound.backend.repository;

import com.lostfound.backend.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByWechatId(String wechatId);

    Optional<UserEntity> findByToken(String token);
}

