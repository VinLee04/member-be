package com.demo.app.config.security;

import com.demo.app.entity.Role;
import com.demo.app.entity.User;
import com.demo.app.repository.UserRepository;
import com.demo.app.service.FileStorageService;
import com.demo.app.service.RoleService;
import com.demo.app.type.DirNameEnum;
import com.demo.app.type.RoleType;
import com.demo.app.type.UserLoginType;
import com.demo.app.utils.CommonFunction;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final Logger log = LoggerFactory.getLogger(CustomOAuth2UserService.class);

    UserRepository userRepository;
    RoleService roleService;
    FileStorageService fileStorageService;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        try {
            return processOAuth2User(userRequest, oAuth2User);
        } catch (Exception ex) {
            throw new OAuth2AuthenticationException(new OAuth2Error("oauth2_error", ex.getMessage(), null), ex);
        }
    }

    private OAuth2User processOAuth2User(OAuth2UserRequest userRequest, OAuth2User oAuth2User) {
        // Xác định provider (google, facebook...)
        UserLoginType provider = UserLoginType.valueOf(userRequest.getClientRegistration()
                .getRegistrationId()
                .toUpperCase());
        log.info("provider type: {}", provider);
        log.info("OAuth2 user attributes: {}", oAuth2User.getAttributes());
        // Trích xuất thông tin người dùng
        OAuth2UserInfo userInfo;

        if (provider.name().equalsIgnoreCase("GOOGLE")) {
            userInfo = OAuth2UserInfo.extractFromGoogle(oAuth2User.getAttributes());
        } else if (provider.name().equalsIgnoreCase("FACEBOOK")) {
            userInfo = OAuth2UserInfo.extractFromFacebook(oAuth2User.getAttributes());
        } else {
            throw new OAuth2AuthenticationException("Đăng nhập với " + provider.name() + " không được hỗ trợ");
        }
        log.info("Extracted OAuth2 User Info: {}", userInfo);

        // Kiểm tra email
        if (userInfo.getEmail() == null || userInfo.getEmail().isEmpty()) {
            log.info("Google OAuth2 did not return an email!");
            throw new OAuth2AuthenticationException("Email không được cung cấp từ " + provider.name());
        }

        // Kiểm tra xem người dùng đã tồn tại chưa
        Optional<User> userOptional = userRepository.findByEmail(userInfo.getEmail());
        User user;
        log.info("Registering new user: {}", userInfo.getEmail());

        if (userOptional.isPresent()) {
            user = userOptional.get();

            // Kiểm tra xem người dùng đã đăng ký với provider này chưa
            if (!user.getLoginType().name().equalsIgnoreCase(provider.name())) {
                throw new OAuth2AuthenticationException("Bạn đã đăng ký với " + user.getLoginType()
                        .name() + user.getProviderUId() + ", vui lòng sử dụng phương thức đó để đăng nhập");
            }

            // Cập nhật thông tin người dùng nếu cần
            user = updateExistingUser(user, userInfo);
        } else {
            // Đăng ký người dùng mới
            log.info("Starting register...");
            user = registerNewUser(userInfo, provider);
        }

        // Tạo OAuth2User với các authorities dựa trên vai trò của người dùng
        List<GrantedAuthority> authorities = Collections.singletonList(new SimpleGrantedAuthority(user.getRole()
                .getName()
                .name()));

        // Trả về OAuth2User với các thông tin cần thiết
        Map<String, Object> attributes = new HashMap<>(oAuth2User.getAttributes());
        attributes.put("user_id", user.getId());

        return new DefaultOAuth2User(authorities, attributes, "email");
    }

    private User registerNewUser(OAuth2UserInfo userInfo, UserLoginType provider) {
        try {
            // Tải ảnh đại diện từ URL (nếu có)
            String avatarUrl = "";
            if (userInfo.getImageUrl() != null && !userInfo.getImageUrl().isEmpty()) {
                MultipartFile avatarFile = CommonFunction.convertUrlToMultipartFile(userInfo.getImageUrl(), userInfo.getEmail());
                avatarUrl = fileStorageService.storeFileById(userInfo.getEmail(), avatarFile, DirNameEnum.USER_AVATAR);
            }

            // Lấy vai trò mặc định
            log.info("Starting find role...");
            Role role = roleService.getByName(RoleType.STAFF);
            log.info("Find role: {}", role.getName());
            // Tạo người dùng mới
            User user = User.builder()
                    .email(userInfo.getEmail())
                    .username(userInfo.getName())
                    .avatar(avatarUrl)
                    .active(true)
                    .role(role)
                    .providerUId(userInfo.getId())
                    .loginType(provider)
                    .build();

            return userRepository.save(user);
        } catch (Exception e) {
            log.info("Không thể đăng ký người dùng");
            throw new OAuth2AuthenticationException("Không thể đăng ký người dùng: " + e.getMessage());
        }
    }

    private User updateExistingUser(User existingUser, OAuth2UserInfo userInfo) {
        // Cập nhật thông tin người dùng nếu cần
        boolean needsUpdate = false;

        if (userInfo.getName() != null && !userInfo.getName().equals(existingUser.getUsername())) {
            existingUser.setUsername(userInfo.getName());
            needsUpdate = true;
        }

        if (userInfo.getId() != null && (existingUser.getProviderUId() == null || !userInfo.getId()
                .equals(existingUser.getProviderUId()))) {
            existingUser.setProviderUId(userInfo.getId());
            existingUser.setLoginType(UserLoginType.valueOf(userInfo.getProvider()));

            needsUpdate = true;
        }

        // Có thể thêm các trường khác để cập nhật

        if (needsUpdate) {
            return userRepository.save(existingUser);
        }

        return existingUser;
    }
}