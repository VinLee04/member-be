package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.response.user.UserInfoRes;
import com.demo.app.dto.response.user.UserManagementRes;
import com.demo.app.dto.response.user.UserShortInfoRes;
import com.demo.app.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    UserService userService;

    @GetMapping("/management")
    public ApiResponse<List<UserManagementRes>> getAllUserForManagement() {
        return ApiResponse.<List<UserManagementRes>>builder().data(userService.getAllUserForManagement()).build();
    }

    @GetMapping("/not-in-department")
    public ApiResponse<List<UserShortInfoRes>> getAllUsersHaveNotJoinDepartmentYet() {
        return ApiResponse.<List<UserShortInfoRes>>builder().data(userService.getAllUsersHaveNotJoinDepartmentYet()).build();
    }

    @GetMapping("/{id}")
    public UserInfoRes getUserInfo(@PathVariable(required = false) String id) {
        return userService.getUserInfo(id);
    }

    @GetMapping("/vinhloi")
    public UserInfoRes getUserDemo() {
        return userService.getUserInfo("b61961d7-8c1d-4cd0-8a0b-aea7f96b644d");
    }

}