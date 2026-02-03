package com.demo.app.dto.response.app_tool;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AppToolManagementRes {
    int id;
    String name;
    String description;
    String logo;
    String status;
    String requesterId;
    String requesterName;
    String requesterAvatar;
    long totalUsage;
}
