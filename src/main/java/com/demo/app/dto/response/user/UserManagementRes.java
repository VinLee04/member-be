package com.demo.app.dto.response.user;

import com.demo.app.type.RoleType;
import com.demo.app.type.UserStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Builder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserManagementRes {
    String id;
    String username;
    String email;
    String kakao;
    @Enumerated(EnumType.STRING)
    RoleType role;
    int age;
    String avatar;
    boolean gender;
    @Enumerated(EnumType.STRING)
    UserStatus status;
    LocalDate joinDt;
    String department;
    boolean active;

    String nationality;
    String flag;
    List<String> languages;

    List<String> positions;
    int totalTask;
    short totalProject;
    short totalAppTool;
    short totalProgrammingTool;
}
