package com.lostfound.backend.web;

import com.lostfound.backend.config.AppProperties;
import com.lostfound.backend.entity.UserEntity;
import com.lostfound.backend.exception.ApiErrorCodes;
import com.lostfound.backend.exception.ApiException;
import com.lostfound.backend.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    private final UserRepository userRepository;
    private final String headerName;

    public AuthInterceptor(UserRepository userRepository, AppProperties appProperties) {
        this.userRepository = userRepository;
        this.headerName = appProperties.getAuth().getHeaderName();
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String path = request.getRequestURI();
        String method = request.getMethod();

        boolean isPublic = path.startsWith("/api/auth/")
                || (path.startsWith("/api/posts") && "GET".equalsIgnoreCase(method));

        String token = request.getHeader(headerName);
        if (token == null || token.isBlank()) {
            if (isPublic) return true;
            throw new ApiException(ApiErrorCodes.UNAUTHORIZED, "未登录");
        }

        UserEntity user = userRepository.findByToken(token)
                .orElseThrow(() -> new ApiException(ApiErrorCodes.UNAUTHORIZED, "登录失效"));
        AuthContext.setCurrentUserId(user.getId());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        AuthContext.clear();
    }
}
