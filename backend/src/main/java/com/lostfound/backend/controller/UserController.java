package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.user.MeResponse;
import com.lostfound.backend.entity.UserEntity;
import com.lostfound.backend.service.AuthService;
import com.lostfound.backend.service.UserService;
import com.lostfound.backend.util.TitleUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final AuthService authService;
    private final UserService userService;

    public UserController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @GetMapping("/me")
    public ApiResponse<MeResponse> me() {
        long userId = authService.requireCurrentUserId();
        UserEntity user = userService.getById(userId);
        return ApiResponse.ok(new MeResponse(
                user.getWechatId(),
                user.getNickname(),
                user.getCreditScore(),
                TitleUtil.getTitleByScore(user.getCreditScore())
        ));
    }
}

