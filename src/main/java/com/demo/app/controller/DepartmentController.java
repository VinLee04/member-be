package com.demo.app.controller;

import com.demo.app.dto.common.ApiResponse;
import com.demo.app.dto.common.IntStringRes;
import com.demo.app.dto.request.department.DepartmentCreationRequest;
import com.demo.app.dto.request.department.MoveUserToAnotherDepartmentReq;
import com.demo.app.dto.response.department.DepartmentManagementRes;
import com.demo.app.dto.response.department.DepartmentRes;
import com.demo.app.dto.response.user.UserManagementSubRes;
import com.demo.app.entity.Department;
import com.demo.app.service.DepartmentService;
import com.demo.app.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
@RequestMapping("/departments")
public class DepartmentController {
    DepartmentService departmentService;
    UserService userService;

    @GetMapping
    public ApiResponse<List<DepartmentRes>> getAllDepartmentForUser() {
        return ApiResponse.<List<DepartmentRes>>builder().data(departmentService.getAllDepartments()).build();
    }

    @GetMapping("/key")
    public ApiResponse<List<IntStringRes>> getListIdAndName() {
        return ApiResponse.<List<IntStringRes>>builder().data(departmentService.getListIdAndNameWhenActive()).build();
    }

    @GetMapping("/join-requests")
    public ApiResponse<List<UserManagementSubRes>> getAllDepartmentJoinRequestForLeader() {
        return ApiResponse.<List<UserManagementSubRes>>builder()
                .data(departmentService.getAllUsersAreRequestingToJoinInDepartment())
                .build();
    }

    @GetMapping("/management")
    public ApiResponse<List<DepartmentManagementRes>> getAllDepartmentManagement() {
        return ApiResponse.<List<DepartmentManagementRes>>builder()
                .data(departmentService.getAllDepartmentsAndSubUser())
                .build();
    }

    @GetMapping("/management/join-requests")
    public ApiResponse<List<DepartmentManagementRes>> getAllDepartmentJoinRequestForManagement() {
        return ApiResponse.<List<DepartmentManagementRes>>builder()
                .data(departmentService.getAllDepartmentsThatUsersAreRequestingToJoin())
                .build();
    }

    @PostMapping
    public ApiResponse<Department> createOne(@RequestBody DepartmentCreationRequest departmentCreationRequest) {
        return ApiResponse.<Department>builder()
                .data(departmentService.createOneDepartment(departmentCreationRequest))
                .build();
    }

    @PutMapping("/set-user-as-leader")
    public ApiResponse<Void> setAsLeader(@RequestParam String userId, @RequestParam int departmentId) {
        userService.setUserAsLeaderOfDepartment(userId, departmentId);
        return ApiResponse.<Void>builder().build();
    }

    @PutMapping("/join/{departmentId}")
    public ApiResponse<Void> joinDepartment(@PathVariable int departmentId) {
        userService.userRequestJoinDepartment(departmentId);
        return ApiResponse.<Void>builder().build();
    }

    @PutMapping("/accpent-join")
    public ApiResponse<Void> acceptJoinDepartment(@RequestBody List<String> userIds) {
        userService.acceptUserJoinTheyDepartment(userIds);
        return ApiResponse.<Void>builder().build();
    }

    @PutMapping("/move-user-to-department")
    public ApiResponse<Void> moveUserToDepartment(@RequestBody MoveUserToAnotherDepartmentReq req) {
        userService.moveUsersToDepartment(req);
        return ApiResponse.<Void>builder().build();
    }

    @PutMapping("/toggle-active/{department}")
    public ApiResponse<Void> toggleActive(@PathVariable int departmentId) {
        departmentService.toggleActive(departmentId);
        return ApiResponse.<Void>builder().build();
    }

    @DeleteMapping
    public ApiResponse<List<Void>> removeUsers(@RequestBody List<String> userIds) {
        userService.removeListUsersDepartment(userIds);
        return ApiResponse.<List<Void>>builder().build();
    }

}
