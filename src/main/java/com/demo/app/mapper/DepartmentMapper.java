package com.demo.app.mapper;


import com.demo.app.dto.request.department.DepartmentCreationRequest;
import com.demo.app.dto.response.department.DepartmentManagementRes;
import com.demo.app.dto.response.department.DepartmentRes;
import com.demo.app.entity.Department;
import com.demo.app.entity.User;
import com.demo.app.repository.DepartmentRepository;
import com.demo.app.repository.UserRepository;
import com.demo.app.type.UserStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class DepartmentMapper {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DepartmentRepository departmentRepository;

    // missing totalProject and members attributes
    @Mapping(target = "totalProject", ignore = true)
    @Mapping(target = "members", ignore = true)
    @Mapping(target = "active", expression = "java(department.isActive() ? \"AVAILABLE\" : \"DISABLED\")")
    abstract DepartmentManagementRes departmentToDepartmentManagementRes(Department department);

    @Mapping(target = "totalProject", ignore = true)
    @Mapping(target = "totalMember", ignore = true)
    @Mapping(target = "totalFree", ignore = true)
    abstract DepartmentRes departmentToDepartmentRes(Department department);

    public DepartmentManagementRes entityToEntityManagementRes(Department department) {
        DepartmentManagementRes response = departmentToDepartmentManagementRes(department);

        response.setMembers(department.getUsers()
                .stream()
                .filter(u -> u.getDepartmentAcceptBy() != null)
                .map(userMapper::toUserManagementSubRes)
                .toList());
        response.setTotalProject(departmentRepository.getTotalProjectFromDepartmentId(department.getId()).size());

        return response;
    }

    public DepartmentManagementRes toDepartmentThatUserIsRequestingToJoin(Department department) {
        DepartmentManagementRes response = departmentToDepartmentManagementRes(department);

        response.setMembers(department.getUsers()
                .stream()
                .filter(u -> u.getDepartmentAcceptBy() == null && u.getDepartment() != null)
                .map(userMapper::toUserManagementSubRes)
                .toList());
        response.setTotalProject(departmentRepository.getTotalProjectFromDepartmentId(department.getId()).size());

        return response;
    }

    public DepartmentRes entityToEntityRes(Department department) {
        DepartmentRes response = departmentToDepartmentRes(department);

        List<User> usersInDepartment = department.getUsers()
                .stream()
                .filter(user -> user.getDepartmentAcceptBy() != null)
                .toList();

        response.setTotalMember(usersInDepartment.size());
        response.setTotalFree(usersInDepartment.stream()
                .filter(u -> u.getStatus().equals(UserStatus.FREE))
                .toList()
                .size());
        response.setTotalProject(departmentRepository.getTotalProjectFromDepartmentId(department.getId()).size());

        return response;
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "users", expression = "java(getUsersByUserIds(creationReq.getUserIds(), username))")
    public abstract Department creationToEntity(DepartmentCreationRequest creationReq, String username);

    public List<User> getUsersByUserIds(List<String> userIds, String username) {
        List<User> users = userRepository.findAllById(userIds);
        users.forEach(user -> user.setDepartmentAcceptBy(username));
        return users;
    }
}
