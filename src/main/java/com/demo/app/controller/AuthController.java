package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.request.user.LoginReq;
import com.demo.app.dto.request.user.UserCreationReq;
import com.demo.app.dto.request.user.UserVerifyCodeReq;
import com.demo.app.dto.response.user.LoginRes;
import com.demo.app.dto.response.user.UserRegisterRes;
import com.demo.app.dto.response.user.UserReturnJwt;
import com.demo.app.service.AuthService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    AuthService authService;

    private final Logger log = LoggerFactory.getLogger(AuthController.class);

    @PostMapping("/register-by-email")
    public ApiResponse<UserRegisterRes> registration(@ModelAttribute UserCreationReq userCreationReq, @RequestPart(value = "avatar", required = false) MultipartFile avatarFile) {
        return ApiResponse.<UserRegisterRes>builder()
                .data(authService.register(userCreationReq, avatarFile))
                .build();
    }

    @PostMapping("/register-by-email/verify")
    public ApiResponse<Void> registrationVerify(@RequestBody UserVerifyCodeReq verifyCodeRequest) {
        authService.verifyRegister(verifyCodeRequest);
        return ApiResponse.<Void>builder().build();
    }

    @GetMapping("/me")
    public ApiResponse<UserReturnJwt> getCurrentUser() {
        return ApiResponse.<UserReturnJwt>builder().data(authService.getInfo()).build();
    }

    @PostMapping("/login")
    public ApiResponse<LoginRes> login(@RequestBody LoginReq req) {
        return ApiResponse.<LoginRes>builder().data(authService.login(req)).build();
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        authService.logout();
        return ApiResponse.<Void>builder().build();
    }

    @GetMapping("/refresh-token")
    public ApiResponse<String> refreshToken() {
        return ApiResponse.<String>builder().data(authService.refreshToken()).build();
    }
}
