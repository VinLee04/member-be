package com.demo.app.config.security;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.exception.ErrorCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

/*
    This component is custom exceptions for authorization or authentication
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final AuthenticationEntryPoint delegate = new BearerTokenAuthenticationEntryPoint();
    private final ObjectMapper mapper;

    public JwtAuthenticationEntryPoint(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {
        this.delegate.commence(request, response, authException);
        response.setContentType("application/json;charset=UTF-8");


        String errorMessage = Optional.ofNullable(authException.getCause())
                .map(Throwable::getMessage)
                .orElse(authException.getMessage());

        // Xác định ErrorCode và custom message dựa trên lỗi
        ErrorCode errorCode = ErrorCode.UNAUTHENTICATED; // Mặc định sử dụng UNAUTHENTICATED

        // Tạo ApiResponse trực tiếp
        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .code(errorCode.getCode())
                .message(errorMessage)
                .status(errorCode.getHttpStatus())
                .build();

        // Ghi response
        mapper.writeValue(response.getWriter(), apiResponse);

        // Đặt HTTP status code
        response.setStatus(errorCode.getHttpStatus());
    }
}
