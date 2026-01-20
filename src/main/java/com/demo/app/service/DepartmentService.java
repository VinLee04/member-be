package com.demo.app.service;

import com.demo.app.dto.common.IntStringRes;
import com.demo.app.dto.request.department.DepartmentCreationRequest;
import com.demo.app.dto.response.department.DepartmentManagementRes;
import com.demo.app.dto.response.department.DepartmentRes;
import com.demo.app.dto.response.user.UserManagementSubRes;
import com.demo.app.entity.Department;
import com.demo.app.entity.User;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import com.demo.app.mapper.DepartmentMapper;
import com.demo.app.mapper.UserMapper;
import com.demo.app.repository.DepartmentRepository;
import com.demo.app.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class DepartmentService {

    DepartmentRepository departmentRepository;
    DepartmentMapper departmentMapper;
    UserRepository userRepository;
    UserMapper userMapper;

    public List<DepartmentManagementRes> getAllDepartmentsAndSubUser() {
        List<Department> departments = departmentRepository.findAll();
        return departments.stream().map(departmentMapper::entityToEntityManagementRes).toList();
    }

    public List<DepartmentRes> getAllDepartments() {
        List<Department> departments = departmentRepository.findAllByActiveTrue();
        return departments.stream().map(departmentMapper::entityToEntityRes).toList();
    }

    public Department getById(int id) {
        return departmentRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.INVALID_KEY));
    }

    public void saveUserAsLeader(int departmentId, User normalUser) {
        Department department = getById(departmentId);
        department.setLeaderId(normalUser.getId());
        department.setLeaderName(normalUser.getUsername());
        department.setLeaderAvatar(normalUser.getAvatar());
        departmentRepository.save(department);
    }

    public void toggleActive(int departmentId) {
        Department department = getById(departmentId);
        department.setActive(!department.isActive());
        departmentRepository.save(department);
    }

    public List<DepartmentManagementRes> getAllDepartmentsThatUsersAreRequestingToJoin() {
        List<Department> departments = departmentRepository.findAll();
        return departments.stream().map(departmentMapper::toDepartmentThatUserIsRequestingToJoin).toList();
    }

    public List<UserManagementSubRes> getAllUsersAreRequestingToJoinInDepartment() {
        return getCurrentUser().getDepartment()
                .getUsers()
                .stream()
                .filter(u -> u.getDepartmentAcceptBy() == null)
                .map(userMapper::toUserManagementSubRes)
                .toList();
    }

    public List<IntStringRes> getListIdAndNameWhenActive() {
        return departmentRepository.getAllIdAndNameWhenActive();
    }

    public Department createOneDepartment(DepartmentCreationRequest creationReq) {
        return departmentMapper.creationToEntity(creationReq, getCurrentUser().getUsername());
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        if (email.equals("anonymousUser")) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        return userRepository.findByEmail(email).orElseThrow(() -> new AppException(ErrorCode.EMAIL_NOT_FOUND));
    }
}
