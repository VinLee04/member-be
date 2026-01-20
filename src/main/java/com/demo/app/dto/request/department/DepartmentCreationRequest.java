package com.demo.app.dto.request.department;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DepartmentCreationRequest {
    String name;
    String description;
    String leaderId;
    String leaderName;
    String leaderAvatar;
    boolean active = true;

    List<String> userIds;
}
