package com.lostfound.backend.service;

import com.lostfound.backend.entity.UserEntity;
import com.lostfound.backend.exception.ApiErrorCodes;
import com.lostfound.backend.exception.ApiException;
import com.lostfound.backend.repository.UserRepository;
import com.lostfound.backend.web.AuthContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public String registerOrLogin(String wechatId, String nickname) {
        UserEntity user = userRepository.findByWechatId(wechatId).orElseGet(() -> {
            UserEntity created = new UserEntity();
            created.setWechatId(wechatId);
            created.setNickname(nickname);
            created.setToken(newToken());
            return created;
        });
        if (nickname != null && !nickname.isBlank()) {
            user.setNickname(nickname);
        }
        if (user.getToken() == null || user.getToken().isBlank()) {
            user.setToken(newToken());
        }
        userRepository.save(user);
        return user.getToken();
    }

    @Transactional
    public String login(String wechatId) {
        UserEntity user = userRepository.findByWechatId(wechatId)
                .orElseThrow(() -> new ApiException(ApiErrorCodes.NOT_FOUND, "用户不存在，请先注册"));
        if (user.getToken() == null || user.getToken().isBlank()) {
            user.setToken(newToken());
            userRepository.save(user);
        }
        return user.getToken();
    }

    public long requireCurrentUserId() {
        Long userId = AuthContext.getCurrentUserId();
        if (userId == null) throw new ApiException(ApiErrorCodes.UNAUTHORIZED, "未登录");
        return userId;
    }

    private static String newToken() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}

