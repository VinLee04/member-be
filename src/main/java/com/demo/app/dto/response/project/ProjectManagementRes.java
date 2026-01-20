package com.demo.app.dto.response.project;

import com.demo.app.dto.response.user.UserProjectManagementSubRes;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectManagementRes {
    String id;
    String name;
    String description;
    String darkLogo;
    String lightLogo;
    String status;
    LocalDate creDt;
    String supporterName;
    String supporterKakao;
    String supporterZalo;
    short totalPage;
    String version;
    String url;
    boolean active;

    List<String> mainProgrammingTools;
    List<UserProjectManagementSubRes> members;
}
