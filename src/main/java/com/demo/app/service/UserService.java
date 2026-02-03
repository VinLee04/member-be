package com.demo.app.service;

import com.demo.app.dto.request.department.MoveUserToAnotherDepartmentReq;
import com.demo.app.dto.response.user.UserInfoRes;
import com.demo.app.dto.response.user.UserManagementRes;
import com.demo.app.dto.response.user.UserShortInfoRes;
import com.demo.app.entity.User;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.mapper.UserMapper;
import com.demo.app.repository.UserRepository;
import com.demo.app.type.RoleType;
import com.demo.app.utils.SecurityUtil;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserService {

    UserRepository userRepository;
    UserMapper userMapper;
    DepartmentService departmentService;
    RoleService roleService;

    public UserInfoRes getUserInfo(String id) {
        User userRes = userRepository.getUserById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        return userMapper.toUserInfoRes(userRes);
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new AppException(ErrorCode.EMAIL_NOT_FOUND));
    }

    public void updateRefreshTokenUser(String refreshToken, String email) {
        User userInDB = getByEmail(email);
        if (!userInDB.getActive()) {
            throw new AppException(ErrorCode.USER_WAS_DELETED);
        }
        userInDB.setRefToken(refreshToken);
        userRepository.save(userInDB);
    }

    public void checkExistByEmail(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new AppException(ErrorCode.EMAIL_EXISTED, " vui lòng dùng email khác!");
        }
    }

    public void userRequestJoinDepartment(int departmentId) {
        User currentUser = getCurrentUser();

        if (currentUser.getDepartmentAcceptBy() != null) {
            throw new AppException(ErrorCode.USER_IN_DEPARTMENT_ALREADY);
        }

        currentUser.setDepartment(departmentService.getById(departmentId));
        userRepository.save(currentUser);
    }

    public void acceptUserJoinTheyDepartment(List<String> userIds) {
        User currentUser = checkRoleLeaderAdminAndGetCurrentUser();

        List<User> userHasNotAccepted = userRepository.findAllById(userIds);
        userHasNotAccepted.forEach(user -> {
            user.setDepartmentAcceptBy(currentUser.getUsername());
        });

        userRepository.saveAll(userHasNotAccepted);
    }

    public void moveUsersToDepartment(MoveUserToAnotherDepartmentReq req) {
        User currentUser = checkRoleLeaderAdminAndGetCurrentUser();

        List<User> selectedUsers = userRepository.findAllById(req.getUserIds());
        selectedUsers.forEach(user -> {
            user.setDepartmentAcceptBy(currentUser.getUsername());
            user.setDepartment(departmentService.getById(req.getDepartmentId()));
        });

        userRepository.saveAll(selectedUsers);
    }

    public User checkRoleLeaderAdminAndGetCurrentUser() {

        User currentUser = getCurrentUser();

        if (!currentUser.getRole().getName().equals(RoleType.ADMIN) && !currentUser.getRole()
                .getName()
                .equals(RoleType.LEADER)) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }
        return currentUser;
    }

    private User getCurrentUser() {
        String email = SecurityUtil.getCurrentUserLogin()
                .orElseThrow(() -> new AppException(ErrorCode.UNAUTHENTICATED));

        return userRepository.findByEmail(email).orElseThrow(() -> new AppException(ErrorCode.UNAUTHENTICATED));
    }

    public void removeListUsersDepartment(List<String> userIds) {
        List<User> users = userRepository.findAllById(userIds);
        users.forEach(user -> {
            user.setDepartment(null);
            user.setDepartmentAcceptBy(null);
        });
        userRepository.saveAll(users);
    }

    public User getById(String id) {
        return userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
    }

    public List<UserManagementRes> getAllUserForManagement() {
        return userRepository.findAll().stream().map(userMapper::toUserManagementRes).toList();
    }

    public void setUserAsLeaderOfDepartment(String userId, int departmentId) {
        checkRoleLeaderAdminAndGetCurrentUser();

        if (!getCurrentUser().getRole().getName().equals(RoleType.ADMIN)) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }

        User normalUser = getById(userId);
        if (!normalUser.getRole().getName().equals(RoleType.LEADER)) {
            normalUser.setRole(roleService.getByName(RoleType.LEADER));
            userRepository.save(normalUser);
        }
        departmentService.saveUserAsLeader(departmentId, normalUser);
    }

    public List<UserShortInfoRes> getAllUsersHaveNotJoinDepartmentYet() {
        return userRepository.getAllShortInfoNotInDepartment();
    }
}
