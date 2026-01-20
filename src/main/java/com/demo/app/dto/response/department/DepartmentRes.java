package com.demo.app.dto.response.department;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DepartmentRes {
    int id;
    String name;
    String description;
    String leaderId;
    String leaderName;
    String leaderAvatar;
    int totalProject;
    int totalMember;
    int totalFree;
}
