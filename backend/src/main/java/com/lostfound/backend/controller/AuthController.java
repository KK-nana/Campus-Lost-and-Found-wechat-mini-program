package com.lostfound.backend.controller;

import com.lostfound.backend.dto.ApiResponse;
import com.lostfound.backend.dto.auth.AuthLoginRequest;
import com.lostfound.backend.dto.auth.AuthRegisterRequest;
import com.lostfound.backend.dto.auth.AuthTokenResponse;
import com.lostfound.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ApiResponse<AuthTokenResponse> register(@Valid @RequestBody AuthRegisterRequest req) {
        String token = authService.registerOrLogin(req.wechatId(), req.nickname());
        return ApiResponse.ok(new AuthTokenResponse(token));
    }

    @PostMapping("/login")
    public ApiResponse<AuthTokenResponse> login(@Valid @RequestBody AuthLoginRequest req) {
        String token = authService.login(req.wechatId());
        return ApiResponse.ok(new AuthTokenResponse(token));
    }
}

