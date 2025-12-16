package com.lostfound.backend.service;

import com.lostfound.backend.entity.UserEntity;
import com.lostfound.backend.exception.ApiErrorCodes;
import com.lostfound.backend.exception.ApiException;
import com.lostfound.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity getById(long id) {
        return userRepository.findById(id).orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "用户不存在"));
    }

    public UserEntity getByToken(String token) {
        return userRepository.findByToken(token).orElseThrow(() -> new ApiException(ApiErrorCodes.UNAUTHORIZED, "登录失效"));
    }
}

