package com.demo.app.dto.response.department;

import com.demo.app.dto.response.user.UserManagementSubRes;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DepartmentManagementRes {
    int id;
    String name;
    String description;
    String leaderId;
    String leaderName;
    String leaderAvatar;
    int totalProject;
    boolean active;
    List<UserManagementSubRes> members;
}
