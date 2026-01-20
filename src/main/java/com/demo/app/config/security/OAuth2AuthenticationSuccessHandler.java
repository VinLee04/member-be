package com.demo.app.config.security;

import com.demo.app.dto.response.user.UserReturnJwt;
import com.demo.app.entity.User;
import com.demo.app.mapper.UserMapper;
import com.demo.app.service.UserService;
import com.demo.app.utils.SecurityUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OAuth2AuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    SecurityUtil securityUtil;
    UserMapper userMapper;
    UserService userService;

    @NonFinal
    @Value("${app.oauth2.redirect-uri}")
    private String redirectUri;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        // Lấy thông tin người dùng từ authentication
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");

        // Tìm user trong DB
        User user = userService.getByEmail(email);

        // Tạo JWT
        UserReturnJwt userReturnJwt = userMapper.userToUserReturnJWT(user);
        String accessToken = securityUtil.createAccessToken(userReturnJwt);
        String refreshToken = securityUtil.createRefreshToken(userReturnJwt);

        // Cập nhật refresh token
        userService.updateRefreshTokenUser(refreshToken, email);

        // ✅ Lưu user vào Security Context để có thể lấy từ @AuthenticationPrincipal
        List<GrantedAuthority> authorities = Collections.singletonList(new SimpleGrantedAuthority(user.getRole()
                .getName().name()));
        Authentication auth = new UsernamePasswordAuthenticationToken(user, null, authorities);
        SecurityContextHolder.getContext().setAuthentication(auth);

        // Tạo URL redirect với token
        String targetUrl = UriComponentsBuilder.fromUriString(redirectUri)
                .queryParam("token", accessToken)
                .build()
                .toUriString();

        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }
}
