package com.demo.app.service;

import com.demo.app.dto.request.user.LoginReq;
import com.demo.app.dto.request.user.UserCreationReq;
import com.demo.app.dto.request.user.UserVerifyCodeReq;
import com.demo.app.dto.response.user.LoginRes;
import com.demo.app.dto.response.user.UserRegisterRes;
import com.demo.app.dto.response.user.UserReturnJwt;
import com.demo.app.entity.Role;
import com.demo.app.entity.User;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.mapper.UserMapper;
import com.demo.app.repository.RoleRepository;
import com.demo.app.repository.UserRepository;
import com.demo.app.type.DirNameEnum;
import com.demo.app.type.RoleType;
import com.demo.app.type.UserLoginType;
import com.demo.app.utils.SecurityUtil;
import com.demo.app.utils.TemplateEmail;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.Random;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AuthService {

    PasswordEncoder passwordEncoder;
    UserRepository userRepo;
    RoleService roleService;
    UserMapper userMapper;

    UserService userService;
    FileStorageService fileStorageService;
    EmailService emailService;
    SecurityUtil securityUtil;
    RestTemplate restTemplate = new RestTemplate();

    public UserRegisterRes register(UserCreationReq userCreationReq, MultipartFile avatarFile) {
        // Kiểm tra điều kiện
        userService.checkExistByEmail(userCreationReq.getEmail());

        Random random = new Random();
        String randomCode = String.format("%06d", random.nextInt(1000000));

        User registerUser = userRequestToUser(userCreationReq, randomCode, avatarFile);
        // Gửi email
        emailService.sendEmail(randomCode, TemplateEmail.SUBJECT_REGISTER, TemplateEmail.EMAIL_TEMPLATE_REGISTER, registerUser);
        return userMapper.userToUserRegisterResponse(userRepo.save(registerUser));
    }

    private User userRequestToUser(UserCreationReq userCreationReq, String randomCode, MultipartFile avatarFile) {
        User user = convertUserRequestToUser(userCreationReq);

        // basic value
        user.setEnable(false);
        user.setVerifyCd(randomCode);

        // upload file
        if (avatarFile != null && !avatarFile.isEmpty()) {
            user.setAvatar(fileStorageService.storeFileById(user.getEmail(), avatarFile, DirNameEnum.USER_AVATAR));
        } else {
            user.setAvatar("https://res.cloudinary.com/dqnoopa0x/image/upload/v1712482876/ooozzfj7t7p1zokgonni.jpg");
        }

        return user;
    }

    public LoginRes login(LoginReq loginReq) {
        User user = userService.getByEmail(loginReq.getEmail());

        boolean checkPassword = passwordEncoder.matches(loginReq.getPassword(), user.getPassword());
        log.info("password encoded : {}", passwordEncoder.encode("123"));
        if (!checkPassword) {
            throw new AppException(ErrorCode.PASSWORD_IS_NOT_MATCHED);
        }

        UserReturnJwt userResponse = userMapper.userToUserReturnJWT(user);

        String accessToken = securityUtil.createAccessToken(userResponse);
        String refreshToken = securityUtil.createRefreshToken(userResponse);

        userService.updateRefreshTokenUser(refreshToken, loginReq.getEmail());

        return new LoginRes(accessToken, userResponse);
    }

    public UserReturnJwt getInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        System.out.printf("user authentication: %s\n", authentication);
        if (authentication instanceof JwtAuthenticationToken jwtAuthToken) {
            Map<String, Object> claims = jwtAuthToken.getTokenAttributes();
            System.out.println("JWT Claims: " + claims);

            String email = claims.get("sub").toString();
            System.out.println("email: " + email);

            return userMapper.userToUserReturnJWT(userService.getByEmail(email));
        }
        throw new RuntimeException("Không thể lấy thông tin người dùng");

    }


    public String refreshToken() {
        User user = userService.getByEmail(SecurityUtil.getCurrentUserLogin()
                .orElseThrow(() -> new AppException(ErrorCode.EMAIL_NOT_FOUND)));

        boolean checkExpiresAtAfterNow = securityUtil.checkValidRefreshToken(user.getRefToken());
        if (!checkExpiresAtAfterNow) {
            user.setRefToken(null);
            userRepo.save(user);
            throw new AppException(ErrorCode.REFRESH_TOKEN_EXPIRED);
        }
        UserReturnJwt res = userMapper.userToUserReturnJWT(user);

        return securityUtil.createAccessToken(res);
    }

    private User convertUserRequestToUser(UserCreationReq userCreationReq) {
        // Lấy ra role mặc định khi user đăng ký
        Role role = roleService.getByName(RoleType.STAFF);

        //   Tạo ra random code để verify account
        Random random = new Random();
        String randomCode = String.format("%06d", random.nextInt(1000000));

        return User.builder()
                .verifyCd(randomCode)
                .role(role)
                .password(passwordEncoder.encode(userCreationReq.getPassword()))
                .username(userCreationReq.getUsername())
                .email(userCreationReq.getEmail())
                .loginType(UserLoginType.EMAIL)
//                .phone(userRequest.getPhone())
//                .address(userRequest.getAddress())
//                .birth_date(userRequest.getBirth_date())
                .build();
    }

    public void verifyRegister(UserVerifyCodeReq req) {
        User user = userService.getByEmail(req.getEmail());

        validateVerifyRegister(user.getEnable(), user.getVerifyCd(), req.getVerifyCode(), user.getEmail());
        saveRegisterUserAfterVerified(user);
    }

    private void validateVerifyRegister(boolean isEnable, String userRealCode, String userInputCode, String email) {
        if (isEnable) throw new AppException(ErrorCode.USER_IS_ENABLED);

        if (!userRealCode.equals(userInputCode)) {
            throw new AppException(ErrorCode.VERIFY_CODE_ID_NOT_MATCHED, String.format("Tài khoảng: %s", email));
        }
    }

    private void saveRegisterUserAfterVerified(User verifiedUser) {
        verifiedUser.setVerifyCd(null);
        verifiedUser.setActive(true);
        userRepo.save(verifiedUser);
    }

    public User getCurrentUser() {
        return userService.getByEmail(SecurityUtil.getCurrentUserLogin()
                .orElseThrow(() -> new AppException(ErrorCode.UNAUTHENTICATED)));
    }

    public void logout() {
//        User user = userService.getUserByEmail(SecurityUtil.getCurrentUserLogin()
//                .orElseThrow(() -> new AppException(ErrorCode.EMAIL_NOT_FOUND)));
//
//        user.setRefToken(null);
        SecurityContextHolder.getContext().setAuthentication(null);
//        userRepo.save(user);
    }
}
